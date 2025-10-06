package com.inuker.bluetooth.library.channel.packet;

import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class ACKPacket extends Packet {
    public static final int BUSY = 2;
    public static final int CANCEL = 4;
    public static final int READY = 1;
    public static final int SUCCESS = 0;
    public static final int SYNC = 5;
    public static final int TIMEOUT = 3;
    private int seq;
    private int status;

    @Override // com.inuker.bluetooth.library.channel.packet.Packet
    public String getName() {
        return Packet.ACK;
    }

    public ACKPacket(int i2) {
        this(i2, 0);
    }

    public ACKPacket(int i2, int i3) {
        this.status = i2;
        this.seq = i3;
    }

    public int getStatus() {
        return this.status;
    }

    public int getSeq() {
        return this.seq;
    }

    @Override // com.inuker.bluetooth.library.channel.packet.Packet
    public byte[] toBytes() {
        ByteBuffer wrap = ByteBuffer.wrap(BUFFER);
        wrap.putShort((short) 0);
        wrap.put((byte) 1);
        wrap.put((byte) 0);
        wrap.putShort((short) this.status);
        wrap.putShort((short) this.seq);
        return wrap.array();
    }

    public String toString() {
        return "ACKPacket{status=" + getStatusDesc(this.status) + ", seq=" + this.seq + AbstractJsonLexerKt.END_OBJ;
    }

    private String getStatusDesc(int i2) {
        for (Field field : getClass().getDeclaredFields()) {
            if ((field.getModifiers() & 24) > 0) {
                try {
                    if (field.get(null) == Integer.valueOf(i2)) {
                        return field.getName();
                    }
                    continue;
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return i2 + "";
    }
}
