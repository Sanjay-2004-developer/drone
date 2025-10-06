package com.inuker.bluetooth.library.channel.packet;

import com.inuker.bluetooth.library.channel.packet.Packet;
import com.inuker.bluetooth.library.utils.ByteUtils;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class DataPacket extends Packet {
    private Packet.Bytes bytes;
    private byte[] crc;
    private int seq;

    @Override // com.inuker.bluetooth.library.channel.packet.Packet
    public String getName() {
        return "data";
    }

    public DataPacket(int i2, Packet.Bytes bytes) {
        this.seq = i2;
        this.bytes = bytes;
    }

    public DataPacket(int i2, byte[] bArr, int i3, int i4) {
        this(i2, new Packet.Bytes(bArr, i3, i4));
    }

    public int getSeq() {
        return this.seq;
    }

    public int getDataLength() {
        return this.bytes.getSize();
    }

    public void setLastFrame() {
        this.bytes.end -= 2;
        this.crc = ByteUtils.get(this.bytes.value, this.bytes.end, 2);
    }

    public byte[] getCrc() {
        return this.crc;
    }

    @Override // com.inuker.bluetooth.library.channel.packet.Packet
    public byte[] toBytes() {
        ByteBuffer allocate;
        int dataLength = getDataLength() + 2;
        if (dataLength == 20) {
            Arrays.fill(BUFFER, (byte) 0);
            allocate = ByteBuffer.wrap(BUFFER);
        } else {
            allocate = ByteBuffer.allocate(dataLength);
        }
        allocate.putShort((short) this.seq);
        fillByteBuffer(allocate);
        return allocate.array();
    }

    public void fillByteBuffer(ByteBuffer byteBuffer) {
        byteBuffer.put(this.bytes.value, this.bytes.start, getDataLength());
    }

    public String toString() {
        return "DataPacket{seq=" + this.seq + ", size=" + this.bytes.getSize() + AbstractJsonLexerKt.END_OBJ;
    }
}
