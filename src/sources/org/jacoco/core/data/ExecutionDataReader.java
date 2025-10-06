package org.jacoco.core.data;

import java.io.IOException;
import java.io.InputStream;
import org.jacoco.core.internal.data.CompactDataInput;

/* loaded from: classes4.dex */
public class ExecutionDataReader {

    /* renamed from: in */
    protected final CompactDataInput f25112in;
    private ISessionInfoVisitor sessionInfoVisitor = null;
    private IExecutionDataVisitor executionDataVisitor = null;
    private boolean firstBlock = true;

    public ExecutionDataReader(InputStream inputStream) {
        this.f25112in = new CompactDataInput(inputStream);
    }

    public void setSessionInfoVisitor(ISessionInfoVisitor iSessionInfoVisitor) {
        this.sessionInfoVisitor = iSessionInfoVisitor;
    }

    public void setExecutionDataVisitor(IExecutionDataVisitor iExecutionDataVisitor) {
        this.executionDataVisitor = iExecutionDataVisitor;
    }

    public boolean read() throws IOException, IncompatibleExecDataVersionException {
        byte b2;
        do {
            int read = this.f25112in.read();
            if (read == -1) {
                return false;
            }
            b2 = (byte) read;
            if (this.firstBlock && b2 != 1) {
                throw new IOException("Invalid execution data file.");
            }
            this.firstBlock = false;
        } while (readBlock(b2));
        return true;
    }

    protected boolean readBlock(byte b2) throws IOException {
        if (b2 == 1) {
            readHeader();
            return true;
        }
        if (b2 == 16) {
            readSessionInfo();
            return true;
        }
        if (b2 == 17) {
            readExecutionData();
            return true;
        }
        throw new IOException(String.format("Unknown block type %x.", Byte.valueOf(b2)));
    }

    private void readHeader() throws IOException {
        if (this.f25112in.readChar() != 49344) {
            throw new IOException("Invalid execution data file.");
        }
        char readChar = this.f25112in.readChar();
        if (readChar != ExecutionDataWriter.FORMAT_VERSION) {
            throw new IncompatibleExecDataVersionException(readChar);
        }
    }

    private void readSessionInfo() throws IOException {
        if (this.sessionInfoVisitor == null) {
            throw new IOException("No session info visitor.");
        }
        this.sessionInfoVisitor.visitSessionInfo(new SessionInfo(this.f25112in.readUTF(), this.f25112in.readLong(), this.f25112in.readLong()));
    }

    private void readExecutionData() throws IOException {
        if (this.executionDataVisitor == null) {
            throw new IOException("No execution data visitor.");
        }
        this.executionDataVisitor.visitClassExecution(new ExecutionData(this.f25112in.readLong(), this.f25112in.readUTF(), this.f25112in.readBooleanArray()));
    }
}
