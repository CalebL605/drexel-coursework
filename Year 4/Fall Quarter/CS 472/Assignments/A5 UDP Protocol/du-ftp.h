#pragma once

#define PROG_MD_CLI     0
#define PROG_MD_SVR     1
#define DEF_PORT_NO     2080
#define FNAME_SZ        150
#define PROG_DEF_FNAME  "test.c"
#define PROG_DEF_SVR_ADDR   "127.0.0.1"

// Message Types
#define FTP_MT_ACK        1              //ACK MSG
#define FTP_MT_SND        2              //SND MSG
#define FTP_MT_CONNECT    4              //Connect MSG
#define FTP_MT_CLOSE      8              //CLOSE MSG
#define FTP_MT_NACK       16             //NEG ACK
#define FTP_MT_FRAGMENT   32             //DGRAM IS A FRAGMENT
#define FTP_MT_ERROR      64             //SIMULATE ERROR

//Message ACKS, ACK OR'ed with Message Type
#define FTP_MT_SNDACK    (FTP_MT_SND     | FTP_MT_ACK)
#define FTP_MT_CNTACK    (FTP_MT_CONNECT | FTP_MT_ACK)
#define FTP_MT_CLOSEACK  (FTP_MT_CLOSE   | FTP_MT_ACK)

// Error Codes
#define FTP_NO_ERROR               0
#define FTP_ERROR_GENERAL         -1
#define FTP_ERROR_PROTOCOL        -2
#define FTP_BUFF_UNDERSIZED       -4
#define FTP_BUFF_OVERSIZED        -8
#define FTP_CONNECTION_CLOSED     -16
#define FTP_ERROR_BAD_DGRAM       -32
#define FTP_ERROR_FILE_NOT_FOUND  -64     // File not found error

typedef struct prog_config{
    int     prog_mode;
    int     port_number;
    char    svr_ip_addr[16];
    char    file_name[128];
} prog_config;

typedef struct ftp_pdu {
    int     proto_ver;
    int     mtype;
    int     seqnum;
    int     dgram_sz;
    int     err_num;
    char    file_name[128];
    char    data[512];
} ftp_pdu;