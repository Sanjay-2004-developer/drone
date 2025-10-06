package com.facebook.ads.redexgen.p284X;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.TreeSet;
import kotlin.p433io.encoding.Base64;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.H9 */
/* loaded from: assets/audience_network.dex */
public final class C4327H9 {
    public static byte[] A05;
    public static String[] A06 = {"j9EfDvchdu1KqySqOAnBSG3JWHZdS12U", "q23SQ5AypNqS8oaKOX4z", "zGl30nZzPzoLIdVG6oXXe73jwI6SvYzS", "XO0PMOb8qpQh9emdWW7Vnqfuo5cp8yJy", "hg0Ynef21ksm7drJYvbGXc6C6VdsLqYq", "sq8Z8cDX36Rb5yN4ZHuInHWL1DTNPmF7", "lpBmIRRiri9NKyd9o68rlNPCbyzvIw2I", "eicGPlwUgu"};
    public boolean A01;
    public final int A02;
    public final String A03;
    public C5175Ux A00 = C5175Ux.A04;
    public final TreeSet<C5173Uv> A04 = new TreeSet<>();

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = copyOfRange.length;
            if (A06[6].charAt(21) != 'N') {
                throw new RuntimeException();
            }
            A06[6] = "ipIPz5SC6v0GmkIAozZhwN70MrudeMSU";
            if (i5 >= length) {
                return new String(copyOfRange);
            }
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 100);
            i5++;
        }
    }

    public static void A02() {
        byte[] bArr = {-79, -9, -14, -6, -3, -10, -11, -65, -77, 7, 2, -77, 42, Base64.padSymbol, 70, 57, 69, 65, 70, Utf8.REPLACEMENT_BYTE, -8, 71, 62, -8};
        String[] strArr = A06;
        if (strArr[4].charAt(2) != strArr[3].charAt(2)) {
            throw new RuntimeException();
        }
        A06[5] = "8leR2nWms8A7PmFgrtQ6nLfJYqb68GHr";
        A05 = bArr;
    }

    static {
        A02();
    }

    public C4327H9(int i2, String str) {
        this.A02 = i2;
        this.A03 = str;
    }

    public static C4327H9 A00(int i2, DataInputStream dataInputStream) throws IOException {
        C4327H9 c4327h9 = new C4327H9(dataInputStream.readInt(), dataInputStream.readUTF());
        if (i2 < 2) {
            long readLong = dataInputStream.readLong();
            C4332HE c4332he = new C4332HE();
            C4331HD.A05(c4332he, readLong);
            c4327h9.A0F(c4332he);
        } else {
            c4327h9.A00 = C5175Ux.A00(dataInputStream);
        }
        return c4327h9;
    }

    public final int A03(int i2) {
        int result = this.A02;
        int i3 = result * 31;
        int result2 = this.A03.hashCode();
        int result3 = i3 + result2;
        if (i2 < 2) {
            long A00 = C4331HD.A00(this.A00);
            return (result3 * 31) + ((int) ((A00 >>> 32) ^ A00));
        }
        return (result3 * 31) + this.A00.hashCode();
    }

    public final long A04(long j2, long j3) {
        C5173Uv A062 = A06(j2);
        if (A062.A01()) {
            return -Math.min(A062.A02() ? Long.MAX_VALUE : A062.A01, j3);
        }
        long j4 = j2 + j3;
        long queryEndPosition = A062.A02 + A062.A01;
        if (queryEndPosition < j4) {
            TreeSet<C5173Uv> treeSet = this.A04;
            if (A06[1].length() != 20) {
                throw new RuntimeException();
            }
            A06[1] = "RgZ5bXDLk5KqdLdfFSHI";
            for (C5173Uv c5173Uv : treeSet.tailSet(A062, false)) {
                long currentEndPosition = c5173Uv.A02;
                if (currentEndPosition > queryEndPosition) {
                    break;
                }
                long currentEndPosition2 = c5173Uv.A02;
                queryEndPosition = Math.max(queryEndPosition, currentEndPosition2 + c5173Uv.A01);
                if (queryEndPosition >= j4) {
                    break;
                }
            }
        }
        return Math.min(queryEndPosition - j2, j3);
    }

    public final C5175Ux A05() {
        return this.A00;
    }

    public final C5173Uv A06(long j2) {
        C5173Uv A01 = C5173Uv.A01(this.A03, j2);
        C5173Uv floor = this.A04.floor(A01);
        if (floor != null && floor.A02 + floor.A01 > j2) {
            return floor;
        }
        TreeSet<C5173Uv> treeSet = this.A04;
        String[] strArr = A06;
        if (strArr[2].charAt(22) != strArr[0].charAt(22)) {
            throw new RuntimeException();
        }
        A06[6] = "nd2bgBSeUAsM9albd5et6NmdTACtd3AP";
        C5173Uv lookupSpan = treeSet.ceiling(A01);
        if (lookupSpan == null) {
            return C5173Uv.A02(this.A03, j2);
        }
        return C5173Uv.A03(this.A03, j2, lookupSpan.A02 - j2);
    }

    public final C5173Uv A07(C5173Uv c5173Uv) throws C4318H0 {
        C4336HI.A04(this.A04.remove(c5173Uv));
        C5173Uv A08 = c5173Uv.A08(this.A02);
        if (c5173Uv.A03.renameTo(A08.A03)) {
            this.A04.add(A08);
            return A08;
        }
        throw new C4318H0(A01(12, 12, 116) + c5173Uv.A03 + A01(8, 4, 47) + A08.A03 + A01(0, 8, 45));
    }

    public final TreeSet<C5173Uv> A08() {
        return this.A04;
    }

    public final void A09(C5173Uv c5173Uv) {
        this.A04.add(c5173Uv);
    }

    public final void A0A(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.A02);
        dataOutputStream.writeUTF(this.A03);
        this.A00.A09(dataOutputStream);
    }

    public final void A0B(boolean z) {
        this.A01 = z;
    }

    public final boolean A0C() {
        return this.A04.isEmpty();
    }

    public final boolean A0D() {
        return this.A01;
    }

    public final boolean A0E(C4324H6 c4324h6) {
        if (this.A04.remove(c4324h6)) {
            c4324h6.A03.delete();
            return true;
        }
        return false;
    }

    public final boolean A0F(C4332HE c4332he) {
        C5175Ux c5175Ux = this.A00;
        C5175Ux oldMetadata = this.A00.A08(c4332he);
        this.A00 = oldMetadata;
        return !oldMetadata.equals(c5175Ux);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C4327H9 c4327h9 = (C4327H9) obj;
        if (this.A02 == c4327h9.A02 && this.A03.equals(c4327h9.A03) && this.A04.equals(c4327h9.A04) && this.A00.equals(c4327h9.A00)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int result = A03(Integer.MAX_VALUE);
        int i2 = result * 31;
        int result2 = this.A04.hashCode();
        return i2 + result2;
    }
}
