/**
 * =============================================================================
 * STUDENT ASSIGNMENT: CRYPTO-SERVER.C
 * =============================================================================
 * 
 * ASSIGNMENT OBJECTIVE:
 * Implement a TCP server that accepts client connections and processes
 * encrypted/plaintext messages. Your focus is on socket programming, connection
 * handling, and the server-side protocol implementation.
 * 
 * =============================================================================
 * WHAT YOU NEED TO IMPLEMENT:
 * =============================================================================
 * 
 * 1. SERVER SOCKET SETUP (start_server function):
 *    - Create a TCP socket using socket()
 *    - Set SO_REUSEADDR socket option (helpful during development)
 *    - Configure server address structure (struct sockaddr_in)
 *    - Bind the socket to the address using bind()
 *    - Start listening with listen()
 *    - Call your server loop function
 *    - Close socket on shutdown
 * 
 * 2. SERVER MAIN LOOP:
 *    - Create a function that handles multiple clients sequentially
 *    - Loop to:
 *      a) Accept incoming connections using accept()
 *      b) Get client's IP address for logging (inet_ntop)
 *      c) Call your client service function
 *      d) Close the client socket when done
 *      e) Return to accept next client (or exit if shutdown requested)
 * 
 * 3. CLIENT SERVICE LOOP:
 *    - Create a function that handles communication with ONE client
 *    - Allocate buffers for sending and receiving
 *    - Maintain session keys (client_key and server_key)
 *    - Loop to:
 *      a) Receive a PDU from the client using recv()
 *      b) Handle recv() return values (0 = closed, <0 = error)
 *      c) Parse the received PDU
 *      d) Check for special commands (exit, server shutdown)
 *      e) Build response PDU based on message type
 *      f) Send response using send()
 *      g) Return appropriate status code when client exits
 *    - Free buffers before returning
 * 
 * 4. RESPONSE BUILDING:
 *    - Consider creating a helper function to build response PDUs
 *    - Handle different message types:
 *      * MSG_KEY_EXCHANGE: Call gen_key_pair(), send client_key to client
 *      * MSG_DATA: Echo back with "echo " prefix
 *      * MSG_ENCRYPTED_DATA: Decrypt, add "echo " prefix, re-encrypt
 *      * MSG_CMD_CLIENT_STOP: No response needed (client will exit)
 *      * MSG_CMD_SERVER_STOP: No response needed (server will exit)
 *    - Set proper direction (DIR_RESPONSE)
 *    - Return total PDU size
 * 
 * =============================================================================
 * ONE APPROACH TO SOLVE THIS PROBLEM:
 * =============================================================================
 * 
 * FUNCTION STRUCTURE:
 * 
 * void start_server(const char* addr, int port) {
 *     // 1. Create TCP socket
 *     // 2. Set SO_REUSEADDR option (for development)
 *     // 3. Configure server address (sockaddr_in)
 *     //    - Handle "0.0.0.0" specially (use INADDR_ANY)
 *     // 4. Bind socket to address
 *     // 5. Start listening (use BACKLOG constant)
 *     // 6. Call your server loop function
 *     // 7. Close socket
 * }
 * 
 * int server_loop(int server_socket, const char* addr, int port) {
 *     // 1. Print "Server listening..." message
 *     // 2. Infinite loop:
 *     //    a) Accept connection (creates new client socket)
 *     //    b) Get client IP using inet_ntop()
 *     //    c) Print "Client connected..." message
 *     //    d) Call service_client_loop(client_socket)
 *     //    e) Check return code:
 *     //       - RC_CLIENT_EXITED: close socket, accept next client
 *     //       - RC_CLIENT_REQ_SERVER_EXIT: close sockets, return
 *     //       - Error: close socket, continue
 *     //    f) Close client socket
 *     // 3. Return when server shutdown requested
 * }
 * 
 * int service_client_loop(int client_socket) {
 *     // 1. Allocate send/receive buffers
 *     // 2. Initialize keys to NULL_CRYPTO_KEY
 *     // 3. Loop:
 *     //    a) Receive PDU from client
 *     //    b) Check recv() return:
 *     //       - 0: client closed, return RC_CLIENT_EXITED
 *     //       - <0: error, return RC_CLIENT_EXITED
 *     //    c) Cast buffer to crypto_msg_t*
 *     //    d) Check for MSG_CMD_SERVER_STOP -> return RC_CLIENT_REQ_SERVER_EXIT
 *     //    e) Build response PDU (use helper function)
 *     //    f) Send response
 *     //    g) Loop back
 *     // 4. Free buffers before returning
 * }
 * 
 * int build_response(crypto_msg_t *request, crypto_msg_t *response, 
 *                    crypto_key_t *client_key, crypto_key_t *server_key) {
 *     // 1. Set response->header.direction = DIR_RESPONSE
 *     // 2. Set response->header.msg_type = request->header.msg_type
 *     // 3. Switch on request type:
 *     //    MSG_KEY_EXCHANGE:
 *     //      - Call gen_key_pair(server_key, client_key)
 *     //      - Copy client_key to response->payload
 *     //      - Set payload_len = sizeof(crypto_key_t)
 *     //    MSG_DATA:
 *     //      - Format: "echo <original message>"
 *     //      - Copy to response->payload
 *     //      - Set payload_len
 *     //    MSG_ENCRYPTED_DATA:
 *     //      - Decrypt request->payload using decrypt_string()
 *     //      - Format: "echo <decrypted message>"
 *     //      - Encrypt result using encrypt_string()
 *     //      - Copy encrypted data to response->payload
 *     //      - Set payload_len
 *     //    MSG_CMD_*:
 *     //      - Set payload_len = 0
 *     // 4. Return sizeof(crypto_pdu_t) + payload_len
 * }
 * 
 * =============================================================================
 * IMPORTANT PROTOCOL DETAILS:
 * =============================================================================
 * 
 * SERVER RESPONSIBILITIES:
 * 1. Generate encryption keys when client requests (MSG_KEY_EXCHANGE)
 * 2. Send the CLIENT'S key to the client (not the server's key!)
 * 3. Keep both keys: server_key (for decrypting client messages)
 *                    client_key (to send to client)
 * 4. Echo messages back with "echo " prefix
 * 5. Handle encrypted data: decrypt -> process -> encrypt -> send
 * 
 * KEY GENERATION:
 *   crypto_key_t server_key, client_key;
 *   gen_key_pair(&server_key, &client_key);
 *   // Send client_key to the client in MSG_KEY_EXCHANGE response
 *   memcpy(response->payload, &client_key, sizeof(crypto_key_t));
 * 
 * DECRYPTING CLIENT DATA:
 *   // Client encrypted with their key, we decrypt with server_key
 *   uint8_t decrypted[MAX_SIZE];
 *   decrypt_string(server_key, decrypted, request->payload, request->header.payload_len);
 *   decrypted[request->header.payload_len] = '\0'; // Null-terminate
 * 
 * ENCRYPTING RESPONSE:
 *   // We encrypt with server_key for client to decrypt with their key
 *   uint8_t encrypted[MAX_SIZE];
 *   int encrypted_len = encrypt_string(server_key, encrypted, plaintext, plaintext_len);
 *   memcpy(response->payload, encrypted, encrypted_len);
 *   response->header.payload_len = encrypted_len;
 * 
 * RETURN CODES:
 *   RC_CLIENT_EXITED          - Client disconnected normally
 *   RC_CLIENT_REQ_SERVER_EXIT - Client requested server shutdown
 *   RC_OK                     - Success
 *   Negative values           - Errors
 * 
 * =============================================================================
 * SOCKET PROGRAMMING REMINDERS:
 * =============================================================================
 * 
 * CREATING AND BINDING:
 *   int sockfd = socket(AF_INET, SOCK_STREAM, 0);
 *   
 *   struct sockaddr_in addr;
 *   memset(&addr, 0, sizeof(addr));
 *   addr.sin_family = AF_INET;
 *   addr.sin_port = htons(port);
 *   addr.sin_addr.s_addr = INADDR_ANY;  // or use inet_pton()
 *   
 *   bind(sockfd, (struct sockaddr*)&addr, sizeof(addr));
 *   listen(sockfd, BACKLOG);
 * 
 * ACCEPTING CONNECTIONS:
 *   struct sockaddr_in client_addr;
 *   socklen_t addr_len = sizeof(client_addr);
 *   int client_sock = accept(server_sock, (struct sockaddr*)&client_addr, &addr_len);
 * 
 * GETTING CLIENT IP:
 *   char client_ip[INET_ADDRSTRLEN];
 *   inet_ntop(AF_INET, &client_addr.sin_addr, client_ip, INET_ADDRSTRLEN);
 * 
 * =============================================================================
 * DEBUGGING TIPS:
 * =============================================================================
 * 
 * 1. Use print_msg_info() to display received and sent PDUs
 * 2. Print client IP when connections are accepted
 * 3. Check all socket operation return values
 * 4. Test with plaintext (MSG_DATA) before trying encryption
 * 5. Verify keys are generated correctly (print key values)
 * 6. Use telnet or netcat to test basic connectivity first
 * 7. Handle partial recv() - though for this assignment, assume full PDU arrives
 * 
 * =============================================================================
 * TESTING RECOMMENDATIONS:
 * =============================================================================
 * 
 * 1. Start simple: Accept connection and echo plain text
 * 2. Test key exchange: Client sends '#', server generates and returns key
 * 3. Test encryption: Client sends '!message', server decrypts, echoes, encrypts
 * 4. Test multiple clients: Connect, disconnect, connect again
 * 5. Test shutdown: Client sends '=', server exits gracefully
 * 6. Test error cases: Client disconnects unexpectedly
 * 
 * Good luck! Server programming requires careful state management!
 * =============================================================================
 */

#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <arpa/inet.h>
#include <sys/socket.h>
#include <stdint.h>
#include "crypto-server.h"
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
        hash ^= (uint8_t)message[i];
        hash = (hash << 1) | (hash >> 7);  // rotate left
    }
    return hash;
}

/* =============================================================================
 * STUDENT TODO: IMPLEMENT THIS FUNCTION
 * =============================================================================
 * This is the main server initialization function. You need to:
 * 1. Create a TCP socket
 * 2. Set socket options (SO_REUSEADDR)
 * 3. Bind to the specified address and port
 * 4. Start listening for connections
 * 5. Call your server loop function
 * 6. Clean up when done
 * 
 * Parameters:
 *   addr - Server bind address (e.g., "0.0.0.0" for all interfaces)
 *   port - Server port number (e.g., 1234)
 * 
 * NOTE: If addr is "0.0.0.0", use INADDR_ANY instead of inet_pton()
 */
void start_server(const char* addr, int port) {
    // 1. Create TCP socket
    int socket_fd = socket(AF_INET, SOCK_STREAM, 0);

    // 2. Set SO_REUSEADDR option (for development)
    int opt = 1;
    setsockopt(socket_fd, SOL_SOCKET, SO_REUSEADDR, &opt, sizeof(opt));

    // 3. Configure server address (sockaddr_in)
    struct sockaddr_in server_addr;
    memset(&server_addr, 0, sizeof(server_addr));
    server_addr.sin_family = AF_INET;
    server_addr.sin_port = htons(port);

    // - Handle "0.0.0.0" specially (use INADDR_ANY)
    if (strcmp(addr, "0.0.0.0") == 0) {
        server_addr.sin_addr.s_addr = INADDR_ANY;
    } else {
        inet_pton(AF_INET, addr, &server_addr.sin_addr);
    }

    // 4. Bind socket to address
    bind(socket_fd, (struct sockaddr*)&server_addr, sizeof(server_addr));

    // 5. Start listening (use BACKLOG constant)
    listen(socket_fd, BACKLOG);

    // 6. Call your server loop function
    server_loop(socket_fd, addr, port);

    // 7. Close socket
    close(socket_fd);
}

int server_loop(int server_socket, const char* addr, int port) {
    // 1. Print "Server listening..." message
    printf("Server listening on %s:%d\n", addr, port);

    // 2. Infinite loop:
    while (1) {
        // a) Accept connection (creates new client socket)
        printf("Waiting for client connection...\n");
        struct sockaddr_in client_addr;
        socklen_t addr_len = sizeof(client_addr);
        int client_socket = accept(server_socket, (struct sockaddr*)&client_addr, &addr_len);

        // b) Get client IP using inet_ntop()
        char client_ip[INET_ADDRSTRLEN];
        inet_ntop(AF_INET, &client_addr.sin_addr, client_ip, INET_ADDRSTRLEN);

        // c) Print "Client connected..." message
        printf("Client connected from %s\n", client_ip);

        // d) Call service_client_loop(client_socket)
        int rc = service_client_loop(client_socket);

        // e) Check return code:
        switch (rc) {
            // - RC_CLIENT_EXITED: close socket, accept next client
            case RC_CLIENT_EXITED:
                close(client_socket);
                break;

            // - RC_CLIENT_REQ_SERVER_EXIT: close sockets, return
            case RC_CLIENT_REQ_SERVER_EXIT:
                close(client_socket);
                printf("Server shutdown requested by client.\n");
                return RC_OK;

            // - Error: close socket, continue
            default:
                close(client_socket);
                continue;
        }

        // f) Print client disconnected message
        printf("Client disconnected.\n");
    }

    // 3. Return when server shutdown requested
    return RC_OK;
}

int service_client_loop(int client_socket) {
    // 1. Allocate send/receive buffers
    uint8_t send_buff[MAX_MSG_SIZE];
    uint8_t recv_buff[MAX_MSG_SIZE];

    // 2. Initialize keys to NULL_CRYPTO_KEY
    crypto_key_t client_key = NULL_CRYPTO_KEY;
    crypto_key_t server_key = NULL_CRYPTO_KEY;

    // 3. Loop:
    while (1) {
        // a) Receive PDU from client
        memset(recv_buff, 0, sizeof(recv_buff));
        int recv_len = recv(client_socket, recv_buff, sizeof(recv_buff), 0);
        
        // b) Check recv() return:
        if (recv_len <= 0) {
            // - 0: client closed, return RC_CLIENT_EXITED
            // - <0: error, return RC_CLIENT_EXITED
            return RC_CLIENT_EXITED;
        }
        
        // c) Cast buffer to crypto_msg_t*
        crypto_msg_t *request = (crypto_msg_t*)recv_buff;

        // d) Check for MSG_CMD_SERVER_STOP -> return RC_CLIENT_REQ_SERVER_EXIT
        if (request->header.msg_type == MSG_CMD_SERVER_STOP) {
            return RC_CLIENT_REQ_SERVER_EXIT;
        }

        // e) Build response PDU (use helper function)
        crypto_msg_t *response = (crypto_msg_t*)send_buff;
        int response_size = build_response(request, response, &client_key, &server_key);

        // f) Send response
        send(client_socket, response, response_size, 0);

        // g) Loop back
    }

    // 4. Memory allocation frees on function exit
    return RC_OK;
}

int build_response(crypto_msg_t *request, crypto_msg_t *response,
                   crypto_key_t *client_key, crypto_key_t *server_key) {
    // Clear response buffer
    memset(response->payload, 0, MAX_MSG_DATA_SIZE);

    // 1. Set response->header.direction = DIR_RESPONSE
    response->header.direction = DIR_RESPONSE;

    // 2. Set response->header.msg_type = request->header.msg_type
    response->header.msg_type = request->header.msg_type;

    // 3. Switch on request type:
    switch (request->header.msg_type) {
        // MSG_KEY_EXCHANGE:
        case MSG_KEY_EXCHANGE:
            // - Call gen_key_pair(server_key, client_key)
            gen_key_pair(server_key, client_key);
            // - Copy client_key to response->payload
            memcpy(response->payload, client_key, sizeof(crypto_key_t));
            // - Set payload_len = sizeof(crypto_key_t)
            response->header.payload_len = sizeof(crypto_key_t);
            break;

        // MSG_DATA:
        case MSG_DATA:
            // - Format: "echo <original message>"
            char echo_msg[MAX_MSG_DATA_SIZE];
            snprintf(echo_msg, sizeof(echo_msg), "echo %.*s", request->header.payload_len, request->payload);
            // - Copy to response->payload
            memcpy(response->payload, echo_msg, strlen(echo_msg));
            response->payload[strlen(echo_msg)] = '\0';
            // - Set payload_len
            response->header.payload_len = strlen(echo_msg);
            break;

        // MSG_ENCRYPTED_DATA:
        case MSG_ENCRYPTED_DATA: 
            // - Decrypt request->payload using decrypt_string()
            uint8_t decrypted[MAX_MSG_DATA_SIZE];
            int decrypt_len = decrypt_string(*server_key, decrypted, request->payload, request->header.payload_len);
            decrypted[decrypt_len] = '\0';
            // - Format: "echo <decrypted message>"
            char echo_decrypted_msg[MAX_MSG_DATA_SIZE];
            snprintf(echo_decrypted_msg, sizeof(echo_decrypted_msg), "echo %.*s", (int)(sizeof(echo_decrypted_msg) - 6), decrypted);
            // - Encrypt result using encrypt_string()
            uint8_t encrypted[MAX_MSG_DATA_SIZE];
            int encrypt_len = encrypt_string(*server_key, encrypted, (uint8_t *)echo_decrypted_msg, strlen(echo_decrypted_msg));
            // - Copy encrypted data to response->payload
            memcpy(response->payload, encrypted, encrypt_len);
            // - Set payload_len
            response->header.payload_len = encrypt_len;
            break;

        // MSG_DIG_SIGNATURE:
        case MSG_DIG_SIGNATURE:
            // Extract encrypted signature: encrypted_sig = request->payload[0]
            uint8_t encrypted_sig = request->payload[0];
            // Extract message: message = &request->payload[1]
            uint8_t *message = &request->payload[1];
            // Decrypt signature: decrypt(server_key, &received_hash, &encrypted_sig, 1)
            uint8_t received_hash;
            decrypt(*server_key, &received_hash, &encrypted_sig, 1);
            // Compute hash of message: computed_hash = compute_hash(message, len-1)
            size_t msg_len = request->header.payload_len - 1;
            uint8_t computed_hash = compute_hash((char *)message, msg_len);
            // keep in [0,63]
            computed_hash &= 0x3F;
            // Verify:
            char echo_hash_msg[MAX_MSG_DATA_SIZE];
            if (received_hash != computed_hash) {
                // Signature verification failed!
                printf("[ERROR] Digital signature verification failed!\n");
                // Send error response
                snprintf(echo_hash_msg, sizeof(echo_hash_msg), "[ERROR] Signature verification failed for: %.*s", (int)msg_len, message);
            } else {
                // Signature valid, process message
                // Create response: "echo <original message>"
                snprintf(echo_hash_msg, sizeof(echo_hash_msg), "echo %.*s", (int)msg_len, message);
            }
            
            // Sign the response:
            // Compute hash of response
            uint8_t hash = compute_hash(echo_hash_msg, strlen(echo_hash_msg));
            // keep in [0,63]
            hash &= 0x3F;

            // Encrypt the hash
            uint8_t encrypted_hash;
            encrypt(*server_key, &encrypted_hash, &hash, 1);

            // Send: [encrypted_hash][response_text]
            // Send back to client
            response->payload[0] = encrypted_hash;
            memcpy(&response->payload[1], echo_hash_msg, strlen(echo_hash_msg));
            response->header.payload_len = 1 + strlen(echo_hash_msg);
            response->payload[response->header.payload_len] = '\0';
            break;

        // MSG_CMD_*:
        case MSG_CMD_CLIENT_STOP:
        case MSG_CMD_SERVER_STOP:
            // - Set payload_len = 0
            response->header.payload_len = 0;
    }

    // 4. Return sizeof(crypto_pdu_t) + payload_len
    return sizeof(crypto_pdu_t) + response->header.payload_len;
}