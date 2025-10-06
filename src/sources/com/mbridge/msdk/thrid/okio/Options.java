package com.mbridge.msdk.thrid.okio;

import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public final class Options extends AbstractList<ByteString> implements RandomAccess {
    final ByteString[] byteStrings;
    final int[] trie;

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b9, code lost:
    
        continue;
     */
    /* renamed from: of */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.mbridge.msdk.thrid.okio.Options m27905of(com.mbridge.msdk.thrid.okio.ByteString... r10) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okio.Options.m27905of(com.mbridge.msdk.thrid.okio.ByteString[]):com.mbridge.msdk.thrid.okio.Options");
    }

    private static void buildTrieRecursive(long j2, Buffer buffer, int i2, List<ByteString> list, int i3, int i4, List<Integer> list2) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Buffer buffer2;
        if (i3 >= i4) {
            throw new AssertionError();
        }
        for (int i10 = i3; i10 < i4; i10++) {
            if (list.get(i10).size() < i2) {
                throw new AssertionError();
            }
        }
        ByteString byteString = list.get(i3);
        ByteString byteString2 = list.get(i4 - 1);
        if (i2 == byteString.size()) {
            int i11 = i3 + 1;
            i6 = i11;
            i5 = list2.get(i3).intValue();
            byteString = list.get(i11);
        } else {
            i5 = -1;
            i6 = i3;
        }
        if (byteString.getByte(i2) != byteString2.getByte(i2)) {
            int i12 = 1;
            for (int i13 = i6 + 1; i13 < i4; i13++) {
                if (list.get(i13 - 1).getByte(i2) != list.get(i13).getByte(i2)) {
                    i12++;
                }
            }
            long intCount = j2 + intCount(buffer) + 2 + (i12 * 2);
            buffer.writeInt(i12);
            buffer.writeInt(i5);
            for (int i14 = i6; i14 < i4; i14++) {
                byte b2 = list.get(i14).getByte(i2);
                if (i14 == i6 || b2 != list.get(i14 - 1).getByte(i2)) {
                    buffer.writeInt(b2 & 255);
                }
            }
            Buffer buffer3 = new Buffer();
            int i15 = i6;
            while (i15 < i4) {
                byte b3 = list.get(i15).getByte(i2);
                int i16 = i15 + 1;
                int i17 = i16;
                while (true) {
                    if (i17 >= i4) {
                        i8 = i4;
                        break;
                    } else {
                        if (b3 != list.get(i17).getByte(i2)) {
                            i8 = i17;
                            break;
                        }
                        i17++;
                    }
                }
                if (i16 == i8 && i2 + 1 == list.get(i15).size()) {
                    buffer.writeInt(list2.get(i15).intValue());
                    i9 = i8;
                    buffer2 = buffer3;
                } else {
                    buffer.writeInt((int) ((intCount(buffer3) + intCount) * (-1)));
                    i9 = i8;
                    buffer2 = buffer3;
                    buildTrieRecursive(intCount, buffer3, i2 + 1, list, i15, i8, list2);
                }
                buffer3 = buffer2;
                i15 = i9;
            }
            Buffer buffer4 = buffer3;
            buffer.write(buffer4, buffer4.size());
            return;
        }
        int min = Math.min(byteString.size(), byteString2.size());
        int i18 = 0;
        for (int i19 = i2; i19 < min && byteString.getByte(i19) == byteString2.getByte(i19); i19++) {
            i18++;
        }
        long intCount2 = 1 + j2 + intCount(buffer) + 2 + i18;
        buffer.writeInt(-i18);
        buffer.writeInt(i5);
        int i20 = i2;
        while (true) {
            i7 = i2 + i18;
            if (i20 >= i7) {
                break;
            }
            buffer.writeInt(byteString.getByte(i20) & 255);
            i20++;
        }
        if (i6 + 1 == i4) {
            if (i7 != list.get(i6).size()) {
                throw new AssertionError();
            }
            buffer.writeInt(list2.get(i6).intValue());
        } else {
            Buffer buffer5 = new Buffer();
            buffer.writeInt((int) ((intCount(buffer5) + intCount2) * (-1)));
            buildTrieRecursive(intCount2, buffer5, i7, list, i6, i4, list2);
            buffer.write(buffer5, buffer5.size());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public ByteString get(int i2) {
        return this.byteStrings[i2];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.byteStrings.length;
    }

    private static int intCount(Buffer buffer) {
        return (int) (buffer.size() / 4);
    }
}
