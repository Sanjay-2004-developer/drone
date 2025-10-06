package com.inuker.bluetooth.library.channel.packet;

import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public abstract class Packet {
    public static final String ACK = "ack";
    static final byte[] BUFFER = new byte[20];
    static final int BUFFER_SIZE = 20;
    public static final String CTR = "ctr";
    public static final String DATA = "data";
    static final int SN_CTR = 0;
    public static final int TYPE_ACK = 1;
    public static final int TYPE_CMD = 0;

    public abstract String getName();

    public abstract byte[] toBytes();

    private static class Header {
        int command;
        int parameter;

        /* renamed from: sn */
        int f14541sn;
        int type;
        byte[] value;

        private Header() {
        }
    }

    static class Bytes {
        int end;
        int start;
        byte[] value;

        Bytes(byte[] bArr, int i2) {
            this(bArr, i2, bArr.length);
        }

        Bytes(byte[] bArr, int i2, int i3) {
            this.value = bArr;
            this.start = i2;
            this.end = i3;
        }

        int getSize() {
            return this.end - this.start;
        }
    }

    private static Header parse(byte[] bArr) {
        Header header = new Header();
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        header.f14541sn = wrap.getShort();
        header.value = bArr;
        if (header.f14541sn == 0) {
            header.type = wrap.get();
            header.command = wrap.get();
            header.parameter = wrap.getInt();
        }
        return header;
    }

    public static Packet getPacket(byte[] bArr) {
        Header parse = parse(bArr);
        if (parse.f14541sn == 0) {
            return getFlowPacket(parse);
        }
        return getDataPacket(parse);
    }

    private static Packet getFlowPacket(Header header) {
        int i2 = header.parameter;
        int i3 = header.type;
        if (i3 == 0) {
            return new CTRPacket(i2 >> 16);
        }
        if (i3 == 1) {
            return new ACKPacket(i2 >> 16, i2 & 65535);
        }
        return new InvalidPacket();
    }

    private static Packet getDataPacket(Header header) {
        return new DataPacket(header.f14541sn, new Bytes(header.value, 2));
    }
}
