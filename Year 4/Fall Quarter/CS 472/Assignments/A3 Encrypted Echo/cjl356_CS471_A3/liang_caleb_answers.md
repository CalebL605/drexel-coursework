# Crypto Echo - Answers

## Author: Caleb Liang (cjl356@drexel.edu)

This document contains my answers to the concept questions for the Crypto Echo assignment and documents the extra credit work I have completed.

---

## Question 1: TCP vs UDP - Why Stateful Communication Matters

**Question:**
This assignment requires you to use TCP instead of UDP. Explain in detail **why TCP is necessary** for this encrypted communication application. In your answer, address:
- What specific features of TCP are essential for maintaining encrypted sessions?
- What would break or become problematic if we used UDP instead?
- How does the stateful nature of TCP support the key exchange and encrypted communication?

**Hint:** Think about what happens to the encryption keys during a session and what TCP guarantees that UDP doesn't.

> **Answer:**
>
> The specific features of TCP that are essential for maintaining encrypted sessions include its connection-oriented nature and its reliable data delivery. TCP establishes a persistent connection between the client and server, which allows for the secure and guaranteed exchange of encryption keys. When the client performs the key exchange with the server, both ends stores the state (the negotiated key pair) which will remain valid for the whole connection until either end terminates the session. This stateful nature of TCP guarantees that every message arrives once, in order, and without loss, so both sides can assume their encryption and decryption steps stay synchronized.
>
> If we used UDP instead, several problems would arise. UDP is connectionless so it does not guarantee message delivery or the order. This means that the key exchange messages could be lost, duplicated, or arrive out of order. If that happens, the client and server would be out of sync regarding the encryption keys, leading to failed decryption attempts. Additionally, since UDP is also stateless, the server would have no way to associate incoming messages with a specific session or key, making it impossible to securely manage encrypted communication.

---

## Question 2: Protocol Data Unit (PDU) Structure Design

**Question:**
Our protocol uses a fixed-structure PDU with a header containing `msg_type`, `direction`, and `payload_len` fields, followed by a variable-length payload. Explain **why we designed the protocol this way** instead of simpler alternatives. Consider:
- Why not just send raw text strings like "ENCRYPT:Hello World"?
- What advantages does the binary PDU structure provide?
- How does this structure make the protocol more robust and extensible?
- What would be the challenges of parsing messages without a structured header?

**Hint:** Think about different types of data (text, binary, encrypted bytes) and how the receiver knows what it's receiving.

> **Answer:**
>
> We designed the protocol with a fixed-structure binary PDU with headers containing `msg_type`, `direction`, and `payload_len` fields to make it more robust and extensible. This allows us to add new `msg_type` codes like `MSG_DIG_SIGNATURE` without needing to edit the existing code as we can simply just add a new case in the message handling logic to accommodate it. It is robust because it provides clear boundaries and metadata for each message, easily allowing the receiver to understand what type of message is being sent, its purpose (request or response), and how much data to expect in the payload. This makes detecting errors easier because if a message claims a 100‑byte payload was sent as the request but fewer bytes are received as a response, we immediately know the packet is incomplete.
>
> Sending raw text strings like "ENCRYPT:Hello World" would be problematic because it lacks clear boundaries and metadata about the message. The receiver would have to parse the string to determine the type of message, which could lead to errors if the format is not strictly followed or if unexpected data is received. Additionally, raw text strings are not suitable for binary data, such as encrypted messages, which may contain non-printable characters that could interfere with string parsing. Without a structured header, the receiver would need complex string scanning and delimiter handling, risking partial reads or accidental misinterpretation of ciphertext. The binary PDU design therefore ensures the protocol remains efficient, unambiguous, and extensible to both text and binary data.

---

## Question 3: The Payload Length Field

**Question:**
TCP is a **stream-oriented protocol** (not message-oriented), yet our PDU includes a `payload_len` field. Explain **why this field is critical** even though TCP delivers all data reliably. In your answer, address:
- How does TCP's stream nature differ from message boundaries?
- What problem does the `payload_len` field solve?
- What would happen if we removed this field and just relied on TCP?
- How does `recv()` work with respect to message boundaries?

**Hint:** Consider what happens when multiple PDUs are sent in rapid succession, or when a large PDU arrives in multiple `recv()` calls.

---

> **Answer:**
>
> TCP's stream-oriented nature means that it treats data as a continuous flow of bytes without inherent message boundaries so it doesn't know when the message ends or begins. This is different from message-oriented protocols, where each message is distinct and separate. The `payload_len` field in our PDU header is critical because it explicitly defines the length of the payload for each message, allowing the receiver to know exactly how many bytes to read from the stream for that specific message.
>
> If we removed the `payload_len` field and relied solely on TCP, the receiver would have no way of determining where one message ends and the next begins. This could lead to situations where the receiver doesn't read the whole message or reads part of one message and part of another, resulting in missing data, corrupted data, or failed decryption attempts. The receiver would have to implement complex logic to guess message boundaries, which is inefficient and can lead to many errors.
>
> The `recv()` function reads data from the TCP stream into a buffer, but it does not guarantee that it will read a complete PDU in one call. It may return fewer bytes than requested, especially for large messages or under high network load. By using the `payload_len` field, the receiver can keep calling `recv()` until it has read the entire payload as specified, ensuring that each message is processed correctly and completely.

## Question 4: Key Exchange Protocol and Session State

**Question:**
The key exchange must happen **before** any encrypted messages can be sent, and keys are **session-specific** (new keys for each connection). Explain **why this design is important** and what problems it solves. Address:
- Why can't we just use pre-shared keys (hardcoded in both client and server)?
- What security or practical benefits come from generating new keys per session?
- What happens if the connection drops after key exchange? Why is this significant?
- How does this relate to the choice of TCP over UDP?

**Hint:** Think about what "session state" means and how it relates to the TCP connection lifecycle.

> **Answer:**
>
> The key exchange happening before any encrypted messages are sent and being session-specific is crucial for both security and practical reasons. Using pre-shared keys that are hardcoded in both the client and server would pose significant security risks, as anyone who gains access to those keys could decrypt all communications between the client and server. This would make the system vulnerable to eavesdropping and man-in-the-middle attacks. By generating new keys for each session, we ensure that even if one session's keys are compromised, it does not affect the security of future sessions.
>
> If the connection drops after the key exchange, the session state is lost, and both the client and server would need to perform a new key exchange upon reconnection. This is significant because it ensures that each session is isolated, and any potential compromise of keys does not persist beyond that session. This design also aligns well with TCP's connection-oriented nature, as TCP maintains the session state throughout the connection lifecycle. If we were using UDP, which is stateless, we would have to implement additional mechanisms to manage session state and key exchanges like custom session identifiers and timeout logic, complicating the protocol and potentially introducing vulnerabilities.

---

## Question 5: The Direction Field in the PDU Header

**Question:**
Every PDU includes a `direction` field (DIR_REQUEST or DIR_RESPONSE), even though the client and server already know their roles. Some might argue this field is redundant. Explain **why we include it anyway** and what value it provides. Consider:
- How does this field aid in debugging and protocol validation?
- What would happen if you accidentally swapped request/response handling code?
- How does it make the protocol more self-documenting?
- Could this protocol be extended to peer-to-peer communication? How does the direction field help?

**Hint:** Think about protocol clarity, error detection, and future extensibility beyond simple client-server.

> **Answer:**
>
> We include the `direction` field in the PDU header because it aids in debugging and protocol validation by making every message explicitly identify its role in the conversation. This clarity helps debugging—tools like the function `print_msg_info()` to display message details can immediately show whether a message is a request or a response, making it easier to trace the flow of communication and identify where things might be going wrong. If the request/response handling code were accidentally swapped, the `direction` field would allow us to catch this error quickly, as we can validate that the receiver is processing the correct type of message based on the expected direction.
> 
> Additionally, the `direction` field makes the protocol more self-documenting. Anyone reading the code or analyzing network traffic can easily understand the purpose of each message without needing to infer it from context. This is particularly useful for people who knows nothing about the implementation details. Furthermore, if we were to extend this protocol to peer-to-peer communication, where roles are not strictly defined as client or server, the `direction` field would be essential in distinguishing between requests and responses from either party. This flexibility would allow both peers to send and receive messages without confusion, maintaining clarity in the communication flow.

---

## Extra Credit Documentation

 - Explain your hash function choice
    > I used the hash function provided in the starter code, which is a simple 1‑byte rolling XOR hash. I thought that this function is suitable for the limited scope of this assignment, providing a basic level of integrity checking so I didn't bother to implement a more complex hash function.

 - Show example interactions
    ```
    Starting TCP client: connecting to 127.0.0.1:1234
    Connected to server 127.0.0.1:1234
    Type messages to send to server.
    Type '-' to quit, or '=' to shutdown the server.
    Press Ctrl+C to exit at any time.
    > $
    [ERROR] No session key established. Cannot send encrypted hash.

    > #
    >>>>>>>>>>>>>>> REQUEST >>>>>>>>>>>>>>>
    -------------------------
    PDU Info:
    Type: KEY_EXCHANGE
    Direction: REQUEST
    Payload Length: 0 bytes
    No Payload
    >>>>>>>>>>>>> END REQUEST >>>>>>>>>>>>>

    <<<<<<<<<<<<<<< RESPONSE <<<<<<<<<<<<<<<
    -------------------------
    PDU Info:
    Type: KEY_EXCHANGE
    Direction: RESPONSE
    Payload Length: 2 bytes
    Payload: Key=0x0527
    <<<<<<<<<<<<< END RESPONSE <<<<<<<<<<<<<

    > $This is a signed message

    Signature Byte: 0x0a (encrypted)
    Message: "This is a signed message"

    >>>>>>>>>>>>>>> REQUEST >>>>>>>>>>>>>>>
    -------------------------
    PDU Info:
    Type: DIGITAL_SIGNATURE
    Direction: REQUEST
    Payload Length: 25 bytes
    Payload: Digital Signature (25 bytes)
    >>>>>>>>>>>>> END REQUEST >>>>>>>>>>>>>

    <<<<<<<<<<<<<<< RESPONSE <<<<<<<<<<<<<<<
    -------------------------
    PDU Info:
    Type: DIGITAL_SIGNATURE
    Direction: RESPONSE
    Payload Length: 30 bytes
    Payload: Digital Signature (30 bytes)
    <<<<<<<<<<<<< END RESPONSE <<<<<<<<<<<<<

    Message: "echo This is a signed message"
    ✓ Server signature verified
    ```

 - Discuss what happens when signature verification fails
    > When signature verification fails, either the client or the server detects that the decrypted hash from the received message does not match the recomputed hash. This indicates that the message may have been tampered with or altered in transit. My implementation responds to this failure by printing an error message depending on which side detected the failure. Client-side failure results in `"[ERROR] Digital signature verification failed!"` and server-side failure results in `"Message: [ERROR] Signature verification failed for: <original text>"`.

 - Describe how this prevents tampering
    > This mechanism prevents tampering by ensuring that any changes to the message content will result in a failed signature verification. Since the digital signature is generated based on the original message and its hash, any alteration to the message will produce a different hash, causing the verification process to fail. This way, both the client and server can trust that the messages they receive are authentic and have not been modified during transmission.
