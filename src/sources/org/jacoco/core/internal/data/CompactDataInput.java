package org.jacoco.core.internal.data;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes4.dex */
public class CompactDataInput extends DataInputStream {
    public CompactDataInput(InputStream inputStream) {
        super(inputStream);
    }

    public int readVarInt() throws IOException {
        int readByte = readByte() & 255;
        return (readByte & 128) == 0 ? readByte : (readByte & 127) | (readVarInt() << 7);
    }

    public boolean[] readBooleanArray() throws IOException {
        int readVarInt = readVarInt();
        boolean[] zArr = new boolean[readVarInt];
        int i2 = 0;
        for (int i3 = 0; i3 < readVarInt; i3++) {
            if (i3 % 8 == 0) {
                i2 = readByte();
            }
            zArr[i3] = (i2 & 1) != 0;
            i2 >>>= 1;
        }
        return zArr;
    }
}
