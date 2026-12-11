/*
 * I used the "Passing the Collaborator" approach because it works and it was the only 
 * approach I remembered how to implement from class because of how simple it is compared 
 * to the other two approaches.
 */

package edu.drexel.se320;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;
import java.io.IOException;

public class MockTests {

    public MockTests() {}

    @Test
    public void test1() throws IOException {
        // Test that if connectTo fails, the client calls no further methods on the connection.
        ServerConnection sc = mock(ServerConnection.class);
        when(sc.connectTo(anyString())).thenReturn(false);
        Client client = new Client(sc);

        assertNull(client.requestFile("server", "file"));
        verify(sc).connectTo("server");
        verifyNoMoreInteractions(sc);
    }

    @Test
    public void test2() throws IOException {
        // Test that if connection succeeds but file is invalid, the client only calls closeConnection.
        ServerConnection sc = mock(ServerConnection.class);
        when(sc.connectTo(anyString())).thenReturn(true);
        when(sc.requestFileContents(anyString())).thenReturn(false);
        Client client = new Client(sc);

        client.requestFile("server", "invalidFile");
        verify(sc).connectTo("server");
        verify(sc).requestFileContents("invalidFile");
        verify(sc).closeConnection();
        verifyNoMoreInteractions(sc);
    }

    @Test
    public void test3() throws IOException {
        // Test that if the file is valid and non-empty, the client ask for some part of the file.
        ServerConnection sc = mock(ServerConnection.class);
        when(sc.connectTo(anyString())).thenReturn(true);
        when(sc.requestFileContents(anyString())).thenReturn(true);
        when(sc.moreBytes()).thenReturn(true, false);
        when(sc.read()).thenReturn("someContent");
        Client client = new Client(sc);

        client.requestFile("server", "validFile");
        verify(sc).connectTo("server");
        verify(sc).requestFileContents("validFile");
        verify(sc, times(2)).moreBytes();
        verify(sc).read();
        verify(sc).closeConnection();
    }

    @Test
    public void test4() throws IOException {
        // Test that if the file is valid but empty, the client returns an empty string.
        ServerConnection sc = mock(ServerConnection.class);
        when(sc.connectTo(anyString())).thenReturn(true);
        when(sc.requestFileContents(anyString())).thenReturn(true);
        when(sc.moreBytes()).thenReturn(false);
        Client client = new Client(sc);

        assertEquals("", client.requestFile("server", "emptyFile"));
        verify(sc).connectTo("server");
        verify(sc).requestFileContents("emptyFile");
        verify(sc).moreBytes();
        verify(sc).closeConnection();
    }

    @Test
    public void test5() throws IOException {
        // Test that if IOException occurs mid-read, client returns null.
        ServerConnection sc = mock(ServerConnection.class);
        when(sc.connectTo(anyString())).thenReturn(true);
        when(sc.requestFileContents(anyString())).thenReturn(true);
        when(sc.moreBytes()).thenReturn(true);
        when(sc.read()).thenThrow(new IOException("Read Error"));
        Client client = new Client(sc);

        assertNull(client.requestFile("server", "file"));
        verify(sc).connectTo("server");
        verify(sc).requestFileContents("file");
        verify(sc).moreBytes();
        verify(sc).read();
    }

    @Test
    public void test6() throws IOException {
        // Test that if IOException occurs while requesting the file, client still closes connection.
        ServerConnection sc = mock(ServerConnection.class);
        when(sc.connectTo(anyString())).thenReturn(true);
        when(sc.requestFileContents(anyString())).thenThrow(new IOException("Request Error"));
        Client client = new Client(sc);

        assertNull(client.requestFile("server", "file"));
        verify(sc).connectTo("server");
        verify(sc).requestFileContents("file");
        verify(sc).closeConnection();
    }

    @Test
    public void test7() throws IOException {
        // Test that if file content starts with "override", it is returned unmodified.
        ServerConnection sc = mock(ServerConnection.class);
        when(sc.connectTo(anyString())).thenReturn(true);
        when(sc.requestFileContents(anyString())).thenReturn(true);
        when(sc.moreBytes()).thenReturn(true, false);
        when(sc.read()).thenReturn("override");
        Client client = new Client(sc);

        assertEquals("override", client.requestFile("server", "fileWithOverride"));
        verify(sc).connectTo("server");
        verify(sc).requestFileContents("fileWithOverride");
        verify(sc, times(2)).moreBytes();
        verify(sc).read();
        verify(sc).closeConnection();
    }

    @Test
    public void test8() throws IOException {
        // Test that if the server returns the file in four pieces in the correct order.
        ServerConnection sc = mock(ServerConnection.class);
        when(sc.connectTo(anyString())).thenReturn(true);
        when(sc.requestFileContents(anyString())).thenReturn(true);
        when(sc.moreBytes()).thenReturn(true, true, true, true, false);
        when(sc.read()).thenReturn("piece1", "piece2", "piece3", "piece4");
        Client client = new Client(sc);

        assertEquals("piece1piece2piece3piece4", client.requestFile("server", "fourPiecesFile"));
        verify(sc).connectTo("server");
        verify(sc).requestFileContents("fourPiecesFile");
        verify(sc, times(4)).read();
        verify(sc, times(5)).moreBytes();
        verify(sc).closeConnection();
    }

    @Test
    public void test9() throws IOException {
        // Test that if read() returns null, client treats it as an empty string.
        ServerConnection sc = mock(ServerConnection.class);
        when(sc.connectTo(anyString())).thenReturn(true);
        when(sc.requestFileContents(anyString())).thenReturn(true);
        when(sc.moreBytes()).thenReturn(true, false);
        when(sc.read()).thenReturn(null);
        Client client = new Client(sc);

        assertEquals("", client.requestFile("server", "fileWithNull"));
        verify(sc).connectTo("server");
        verify(sc).requestFileContents("fileWithNull");
        verify(sc, times(2)).moreBytes();
        verify(sc).read();
        verify(sc).closeConnection();
    }

    @Test
    public void test10a() throws IOException {
        // Test IOException on connectTo.
        ServerConnection sc = mock(ServerConnection.class);
        when(sc.connectTo(anyString())).thenThrow(new IOException("Connect Error"));
        Client client = new Client(sc);

        assertNull(client.requestFile("server", "file"));
        verify(sc).connectTo("server");
    }

    @Test
    public void test10b() throws IOException {
        // Test IOException on requestFileContents.
        ServerConnection sc = mock(ServerConnection.class);
        when(sc.connectTo(anyString())).thenReturn(true);
        when(sc.requestFileContents(anyString())).thenThrow(new IOException("Request Error"));
        Client client = new Client(sc);

        assertNull(client.requestFile("server", "file"));
        verify(sc).connectTo("server");
        verify(sc).requestFileContents("file");
    }

    @Test
    public void test10c() throws IOException {
        // Test IOException on moreBytes.
        ServerConnection sc = mock(ServerConnection.class);
        when(sc.connectTo(anyString())).thenReturn(true);
        when(sc.requestFileContents(anyString())).thenReturn(true);
        when(sc.moreBytes()).thenThrow(new IOException("More Bytes Error"));
        Client client = new Client(sc);

        assertNull(client.requestFile("server", "file"));
        verify(sc).connectTo("server");
        verify(sc).requestFileContents("file");
        verify(sc).moreBytes();
    }

    @Test
    public void test10d() throws IOException {
        // Test IOException on read.
        ServerConnection sc = mock(ServerConnection.class);
        when(sc.connectTo(anyString())).thenReturn(true);
        when(sc.requestFileContents(anyString())).thenReturn(true);
        when(sc.moreBytes()).thenReturn(true);
        when(sc.read()).thenThrow(new IOException("Read Error"));
        Client client = new Client(sc);

        assertNull(client.requestFile("server", "file"));
        verify(sc).connectTo("server");
        verify(sc).requestFileContents("file");
        verify(sc).moreBytes();
        verify(sc).read();
    }

    @Test
    public void test10e() throws IOException {
        // Test IOException on closeConnection.
        ServerConnection sc = mock(ServerConnection.class);
        when(sc.connectTo(anyString())).thenReturn(true);
        when(sc.requestFileContents(anyString())).thenReturn(true);
        when(sc.moreBytes()).thenReturn(false);
        doThrow(new IOException("Close Error")).when(sc).closeConnection();
        Client client = new Client(sc);

        assertNull(client.requestFile("server", "file"));
        verify(sc).connectTo("server");
        verify(sc).requestFileContents("file");
        verify(sc).moreBytes();
        verify(sc).closeConnection();
    }
}

