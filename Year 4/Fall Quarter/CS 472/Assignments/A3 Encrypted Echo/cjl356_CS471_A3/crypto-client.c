/**
 * =============================================================================
 * STUDENT ASSIGNMENT: CRYPTO-CLIENT.C
 * =============================================================================
 * 
 * ASSIGNMENT OBJECTIVE:
 * Implement a TCP client that communicates with a server using an encrypted
 * protocol. Your focus is on socket programming and network communication.
 * The cryptographic functions are provided for you in crypto-lib.
 * 
 * =============================================================================
 * WHAT YOU NEED TO IMPLEMENT:
 * =============================================================================
 * 
 * 1. SOCKET CONNECTION (start_client function):
 *    - Create a TCP socket using socket()
 *    - Configure the server address structure (struct sockaddr_in)
 *    - Connect to the server using connect()
 *    - Handle connection errors appropriately
 *    - Call your communication loop function
 *    - Close the socket when done
 * 
 * 2. CLIENT COMMUNICATION LOOP:
 *    - Create a function that handles the request/response cycle
 *    - Allocate buffers for sending and receiving data
 *    - Maintain a session key (crypto_key_t) for encryption
 *    - Loop to:
 *      a) Get user command using get_command() (provided below)
 *      b) Build a PDU (Protocol Data Unit) from the command
 *      c) Send the PDU to the server using send()
 *      d) Receive the server's response using recv()
 *      e) Process the response (extract key, decrypt data, etc.)
 *      f) Handle exit commands and connection closures
 *    - Free allocated buffers before returning
 * 
 * 3. PDU CONSTRUCTION:
 *    - Consider creating a helper function to build PDUs
 *    - Fill in the PDU header (msg_type, direction, payload_len)
 *    - For MSG_DATA: copy plaintext to payload
 *    - For MSG_ENCRYPTED_DATA: use encrypt_string() to encrypt before copying
 *    - For MSG_KEY_EXCHANGE: no payload needed
 *    - For command messages: no payload needed
 *    - Return the total PDU size (header + payload)
 * 
 * =============================================================================
 * ONE APPROACH TO SOLVE THIS PROBLEM:
 * =============================================================================
 * 
 * FUNCTION STRUCTURE:
 * 
 * void start_client(const char* addr, int port) {
 *     // 1. Create TCP socket
 *     // 2. Configure server address (sockaddr_in)
 *     // 3. Connect to server
 *     // 4. Print connection confirmation
 *     // 5. Call your communication loop function
 *     // 6. Close socket
 *     // 7. Print disconnection message
 * }
 * 
 * int client_loop(int socket_fd) {
 *     // 1. Allocate buffers (send, receive, input)
 *     // 2. Initialize session_key to NULL_CRYPTO_KEY
 *     // 3. Loop:
 *     //    a) Call get_command() to get user input
 *     //    b) Build PDU from command (use helper function)
 *     //    c) Send PDU using send()
 *     //    d) If exit command, break after sending
 *     //    e) Receive response using recv()
 *     //    f) Handle recv() return values (0 = closed, <0 = error)
 *     //    g) Process response:
 *     //       - If MSG_KEY_EXCHANGE: extract key from payload
 *     //       - If MSG_ENCRYPTED_DATA: decrypt using decrypt_string()
 *     //       - Print results
 *     //    h) Loop back
 *     // 4. Free buffers
 *     // 5. Return success/error code
 * }
 * 
 * int build_packet(const msg_cmd_t *cmd, crypto_msg_t *pdu, crypto_key_t key) {
 *     // 1. Set pdu->header.msg_type = cmd->cmd_id
 *     // 2. Set pdu->header.direction = DIR_REQUEST
 *     // 3. Based on cmd->cmd_id:
 *     //    - MSG_DATA: copy cmd->cmd_line to payload, set length
 *     //    - MSG_ENCRYPTED_DATA: encrypt cmd->cmd_line, set length
 *     //    - MSG_KEY_EXCHANGE: set length to 0
 *     //    - Command messages: set length to 0
 *     // 4. Return sizeof(crypto_pdu_t) + payload_len
 * }
 * 
 * =============================================================================
 * IMPORTANT PROTOCOL DETAILS:
 * =============================================================================
 * 
 * PDU STRUCTURE:
 *   typedef struct crypto_pdu {
 *       uint8_t  msg_type;      // MSG_DATA, MSG_ENCRYPTED_DATA, etc.
 *       uint8_t  direction;     // DIR_REQUEST or DIR_RESPONSE
 *       uint16_t payload_len;   // Length of payload in bytes
 *   } crypto_pdu_t;
 * 
 *   typedef struct crypto_msg {
 *       crypto_pdu_t header;
 *       uint8_t      payload[]; // Flexible array
 *   } crypto_msg_t;
 * 
 * MESSAGE TYPES (from protocol.h):
 *   MSG_KEY_EXCHANGE     - Request/send encryption key
 *   MSG_DATA             - Plain text message
 *   MSG_ENCRYPTED_DATA   - Encrypted message (requires session key)
 *   MSG_CMD_CLIENT_STOP  - Client exit command
 *   MSG_CMD_SERVER_STOP  - Server shutdown command
 * 
 * TYPICAL MESSAGE FLOW:
 *   1. Client sends MSG_KEY_EXCHANGE request
 *   2. Server responds with MSG_KEY_EXCHANGE + key in payload
 *   3. Client extracts key: memcpy(&session_key, response->payload, sizeof(crypto_key_t))
 *   4. Client can now send MSG_ENCRYPTED_DATA
 *   5. Server responds with MSG_ENCRYPTED_DATA
 *   6. Client decrypts using decrypt_string()
 * 
 * =============================================================================
 * CRYPTO LIBRARY FUNCTIONS YOU'LL USE:
 * =============================================================================
 * 
 * int encrypt_string(crypto_key_t key, uint8_t *out, uint8_t *in, size_t len)
 *   - Encrypts a string before sending
 *   - Returns number of encrypted bytes or negative on error
 * 
 * int decrypt_string(crypto_key_t key, uint8_t *out, uint8_t *in, size_t len)
 *   - Decrypts received data
 *   - Returns number of decrypted chars or negative on error
 *   - NOTE: Output is NOT null-terminated, you must add '\0'
 * 
 * void print_msg_info(crypto_msg_t *msg, crypto_key_t key, int mode)
 *   - Prints PDU details for debugging
 *   - Use CLIENT_MODE for the mode parameter
 *   - VERY helpful for debugging your protocol!
 * 
 * =============================================================================
 * DEBUGGING TIPS:
 * =============================================================================
 * 
 * 1. Use print_msg_info() before sending and after receiving
 * 2. Check return values from ALL socket operations
 * 3. Verify payload_len matches actual data length
 * 4. Remember: recv() may return less bytes than expected
 * 5. Encrypted data requires a valid session key (check for NULL_CRYPTO_KEY)
 * 6. Use printf() liberally to trace program flow
 * 
 * =============================================================================
 * TESTING RECOMMENDATIONS:
 * =============================================================================
 * 
 * 1. Start simple: Get plain MSG_DATA working first
 * 2. Test key exchange: Send '#' command
 * 3. Test encryption: Send '!message' after key exchange
 * 4. Test exit commands: '-' for client exit, '=' for server shutdown
 * 5. Test error cases: What if server closes unexpectedly?
 * 
 * Good luck! Remember: Focus on the socket operations. The crypto is done!
 * =============================================================================
 */

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <arpa/inet.h>
#include <sys/socket.h>
#include <stdint.h>
#include "crypto-client.h"
#include "crypto-lib.h"
#include "protocol.h"

/**
 * =============================================================================
 * PROVIDED HELPER FUNCTION: compute_hash()
 * =============================================================================
 * Create a simple one-byte hash of the message for digital signature.
 */
static uint8_t compute_hash(const char *message, size_t len) {
    uint8_t hash = 0;
    for (size_t i = 0; i < len; i++) {
        hash ^= message[i];  // XOR all bytes
        hash = (hash << 1) | (hash >> 7);  // Rotate left
    }
    return hash;
}

/* =============================================================================
 * STUDENT TODO: IMPLEMENT THIS FUNCTION
 * =============================================================================
 * This is the main client function. You need to:
 * 1. Create a TCP socket
 * 2. Connect to the server
 * 3. Call your communication loop
 * 4. Clean up and close the socket
 * 
 * Parameters:
 *   addr - Server IP address (e.g., "127.0.0.1")
 *   port - Server port number (e.g., 1234)
 */
void start_client(const char* addr, int port) {
    // 1. Create TCP socket
    int sockfd = socket(AF_INET, SOCK_STREAM, 0);

    // 2. Configure server address (sockaddr_in)
    struct sockaddr_in server_addr;
    memset(&server_addr, 0, sizeof(server_addr));
    server_addr.sin_family = AF_INET;
    server_addr.sin_port = htons(port);
    inet_pton(AF_INET, addr, &server_addr.sin_addr);

    // 3. Connect to server
    int result = connect(sockfd, (struct sockaddr*)&server_addr, sizeof(server_addr));

    // 4. Print connection confirmation
    if (result == 0) {
        printf("Connected to server %s:%d\n", addr, port);
        printf("Type messages to send to server.\n");
        printf("Type '-' to quit, or '=' to shutdown the server.\n");
        printf("Press Ctrl+C to exit at any time.\n");
    } else {
        printf("Failed to connect to server %s:%d\n", addr, port);
        printf("Enter any key or press Ctrl+C to quit.\n");
    }

    // 5. Call the communication loop function
    client_loop(sockfd);

    // 6. Close socket
    close(sockfd); 

    // 7. Print disconnection message
    printf("Exiting client...\n");
    printf("Client disconnected.\n");
}

int client_loop(int socket_fd) {
    // 1. Allocate buffers (send, receive, input)
    uint8_t send_buff[MAX_MSG_SIZE];
    uint8_t recv_buff[MAX_MSG_SIZE];
    char input_buff[MAX_MSG_SIZE];

    // 2. Initialize session_key to NULL_CRYPTO_KEY
    crypto_key_t session_key = NULL_CRYPTO_KEY;

    // 3. Loop:
    while (1) {
        // a) Call get_command() to get user input
        msg_cmd_t command;
        int cmd_result = get_command(input_buff, sizeof(input_buff), &command);
        if (cmd_result != CMD_EXECUTE) {
            continue; 
        }
        
        // b) Build PDU from command (use helper function)
        crypto_msg_t *pdu = (crypto_msg_t *)send_buff;
        int pdu_size = build_packet(&command, pdu, session_key);
        if (pdu_size < 0) {
            continue;
        }

        // c) Send PDU using send()
        send(socket_fd, pdu, pdu_size, 0);
        print_msg_info(pdu, session_key, CLIENT_MODE);

        // d) If exit command, break after sending
        if (command.cmd_id == MSG_CMD_CLIENT_STOP || command.cmd_id == MSG_CMD_SERVER_STOP) {
            break;
        }

        // e) Receive response using recv()
        memset(recv_buff, 0, sizeof(recv_buff));
        int recv_len = recv(socket_fd, recv_buff, sizeof(recv_buff), 0);

        // f) Handle recv() return values (0 = closed, <0 = error)
        if (recv_len == 0) {
            printf("Server closed the connection.\n");
            break;
        } else if (recv_len < 0) {
            printf("Error receiving data from server.\n");
            break;
        }

        // g) Process response:
        crypto_msg_t *response = (crypto_msg_t *)recv_buff;    
        print_msg_info(response, session_key, CLIENT_MODE);
        
        switch (response->header.msg_type) {
            // - If MSG_KEY_EXCHANGE: extract key from payload
            case MSG_KEY_EXCHANGE:
                memcpy(&session_key, response->payload, sizeof(session_key));
                break;

            // - If MSG_ENCRYPTED_DATA: decrypt using decrypt_string()
            case MSG_ENCRYPTED_DATA:
                uint8_t decrypted[MAX_MSG_SIZE];
                int decrypt_len = decrypt_string(session_key, decrypted, response->payload, response->header.payload_len);
                if (decrypt_len < 0) {
                    printf("[ERROR] Failed to decrypt response.\n\n");
                    return RC_DECRYPTION_ERR;
                } else {
                    decrypted[decrypt_len] = '\0';
                }
                break;

            // - If MSG_DIG_SIGNATURE: decrypt hash and verify
            case MSG_DIG_SIGNATURE:
                // Extract encrypted signature: encrypted_sig = response->payload[0]
                uint8_t encrypted_sig = response->payload[0];
                // Extract message: message = &response->payload[1]
                uint8_t *message = &response->payload[1];
                // Decrypt signature: decrypt(session_key, &received_hash, &encrypted_sig, 1)
                uint8_t received_hash;
                decrypt(session_key, &received_hash, &encrypted_sig, 1);
                // Compute hash of message: computed_hash = compute_hash(message, len-1)
                size_t msg_len = response->header.payload_len - 1;
                uint8_t computed_hash = compute_hash((char *)message, msg_len);
                // keep in [0,63]
                computed_hash &= 0x3F;
                // Verify
                if (received_hash != computed_hash) {
                    printf("[WARNING] Server response signature invalid!\n");
                } else {
                    printf("Message: \"%.*s\"\n", (int)msg_len, message);
                    printf("✓ Server signature verified\n\n");
                }
                break;
        }
    }

    // 4. Buffers free automatically on function exit
    // 5. Return success code
    return RC_OK;
}

int build_packet(const msg_cmd_t *cmd, crypto_msg_t *pdu, crypto_key_t key) {
    // 1. Set pdu->header.msg_type = cmd->cmd_id
    pdu->header.msg_type = cmd->cmd_id;

    // 2. Set pdu->header.direction = DIR_REQUEST
    pdu->header.direction = DIR_REQUEST;

    // 3. Based on cmd->cmd_id:
    switch (cmd->cmd_id) {
        // - MSG_DATA: copy cmd->cmd_line to payload, set length
        case MSG_DATA:
            size_t msg_len = strlen(cmd->cmd_line);
            memcpy(pdu->payload, cmd->cmd_line, msg_len);
            pdu->payload[msg_len] = '\0';
            pdu->header.payload_len = msg_len;
            break;
        
        // - MSG_ENCRYPTED_DATA: encrypt cmd->cmd_line, set length
        case MSG_ENCRYPTED_DATA:
            if (key == NULL_CRYPTO_KEY) {
                printf("[ERROR] No session key established. Cannot send encrypted data.\n\n");
                return RC_ENCRYPTION_ERR;
            }
            int encrypt_len = encrypt_string(key, pdu->payload, (uint8_t *)cmd->cmd_line, strlen(cmd->cmd_line));
            if (encrypt_len < 0) {
                printf("[ERROR] Failed to encrypt message.\n\n");
                return RC_ENCRYPTION_ERR;
            }
            pdu->header.payload_len = encrypt_len;
            break;

        // - MSG_KEY_EXCHANGE: set length to 0
        case MSG_KEY_EXCHANGE:
            pdu->header.payload_len = 0;
            break;

        // - MSG_DIG_SIGNATURE: compute hash, encrypt it, build payload, set length
        case MSG_DIG_SIGNATURE:
            if (key == NULL_CRYPTO_KEY) {
                printf("[ERROR] No session key established. Cannot send encrypted hash.\n\n");
                return RC_ENCRYPTION_ERR;
            }
            // Compute hash of the message
            size_t msg_hash_len = strlen(cmd->cmd_line);
            uint8_t hash = compute_hash(cmd->cmd_line, msg_hash_len);
            // keep in [0,63]
            hash &= 0x3F;
            // Encrypt the hash
            uint8_t encrypted_hash;
            encrypt(key, &encrypted_hash, &hash, 1);
            // Build the payload: [encrypted_hash_byte][plaintext_message]
            pdu->payload[0] = encrypted_hash;
            memcpy(&pdu->payload[1], cmd->cmd_line, msg_hash_len);
            pdu->header.payload_len = 1 + msg_hash_len;
            // Print signature and message
            printf("\nSignature Byte: 0x%02x (encrypted)\n", encrypted_hash);
            printf("Message: \"%s\"\n\n", cmd->cmd_line);
            break;

        // - Command messages: set length to 0
        case MSG_CMD_CLIENT_STOP:
        case MSG_CMD_SERVER_STOP:
            pdu->header.payload_len = 0;
            break;
    }

    // 4. Return sizeof(crypto_pdu_t) + payload_len
    return sizeof(crypto_pdu_t) + pdu->header.payload_len;
}

/* =============================================================================
 * PROVIDED HELPER FUNCTION: get_command()
 * =============================================================================
 * This function is FULLY IMPLEMENTED for you. It handles user input and
 * interprets special command characters.
 * 
 * HOW TO USE:
 *   char input_buffer[MAX_MSG_DATA_SIZE];
 *   msg_cmd_t command;
 *   int result = get_command(input_buffer, MAX_MSG_DATA_SIZE, &command);
 *   if (result == CMD_EXECUTE) {
 *       // command.cmd_id contains the message type
 *       // command.cmd_line contains the message text (or NULL)
 *   } else {
 *       // CMD_NO_EXEC means skip this command (like '?' for help)
 *   }
 * 
 * COMMAND FORMAT:
 *   Regular text      -> MSG_DATA (plain text message)
 *   !<message>        -> MSG_ENCRYPTED_DATA (encrypt the message)
 *   #                 -> MSG_KEY_EXCHANGE (request encryption key)
 *   -                 -> MSG_CMD_CLIENT_STOP (exit client)
 *   =                 -> MSG_CMD_SERVER_STOP (shutdown server)
 *   ?                 -> Show help (returns CMD_NO_EXEC)
 * 
 * RETURN VALUES:
 *   CMD_EXECUTE  - Command should be sent to server (use cmd_id and cmd_line)
 *   CMD_NO_EXEC  - Command was handled locally (like help), don't send
 * 
 * IMPORTANT NOTES:
 *   - The returned cmd_line is a pointer into cmd_buff (no need to free)
 *   - For commands without data (like '#'), cmd_line will be NULL
 *   - For '!' commands, cmd_line points to text AFTER the '!' character
 */
int get_command(char *cmd_buff, size_t cmd_buff_sz, msg_cmd_t *msg_cmd)
{
    if ((cmd_buff == NULL) || (cmd_buff_sz == 0)) return CMD_NO_EXEC;

    printf("> ");
    fflush(stdout);
    
    // Get input from user
    if (fgets(cmd_buff, cmd_buff_sz, stdin) == NULL) {
        printf("[WARNING] Error reading input command.\n\n");
        return CMD_NO_EXEC;
    }
    
    // Remove trailing newline
    cmd_buff[strcspn(cmd_buff, "\n")] = '\0';

    // Interpret the command based on first character
    switch (cmd_buff[0]) {
        case '!':
            // Encrypted message - everything after '!' is the message
            msg_cmd->cmd_id = MSG_ENCRYPTED_DATA;
            msg_cmd->cmd_line = cmd_buff + 1; // Skip the '!' character
            return CMD_EXECUTE;
            
        case '#':
            // Key exchange request - no message data
            msg_cmd->cmd_id = MSG_KEY_EXCHANGE;
            msg_cmd->cmd_line = NULL;
            return CMD_EXECUTE;
            
        case '$':
            // Digital signature command
            msg_cmd->cmd_id = MSG_DIG_SIGNATURE;
            msg_cmd->cmd_line = cmd_buff + 1;
            return CMD_EXECUTE;
            
        case '-':
            // Client exit command
            msg_cmd->cmd_id = MSG_CMD_CLIENT_STOP;
            msg_cmd->cmd_line = NULL;
            return CMD_EXECUTE;
            
        case '=':
            // Server shutdown command
            msg_cmd->cmd_id = MSG_CMD_SERVER_STOP;
            msg_cmd->cmd_line = NULL;
            return CMD_EXECUTE;
            
        case '?':
            // Help - display available commands
            msg_cmd->cmd_id = MSG_HELP_CMD;
            msg_cmd->cmd_line = NULL;
            printf("Available commands:\n");
            printf("  <message>  : Send plain text message\n");
            printf("  !<message> : Send encrypted message (requires key exchange first)\n");
            printf("  #          : Request key exchange from server\n");
            printf("  $<message> : Send message with digital signature\n");
            printf("  ?          : Show this help message\n");
            printf("  -          : Exit the client\n");
            printf("  =          : Exit the client and request server shutdown\n\n");
            return CMD_NO_EXEC;
            
        default:
            // Regular text message
            msg_cmd->cmd_id = MSG_DATA;
            msg_cmd->cmd_line = cmd_buff;
            return CMD_EXECUTE;
    }
    
    return CMD_NO_EXEC;
}