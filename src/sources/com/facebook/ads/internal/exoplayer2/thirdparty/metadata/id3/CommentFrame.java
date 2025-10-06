package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.p284X.C4100DO;
import com.facebook.ads.redexgen.p284X.C4377Hx;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class CommentFrame extends Id3Frame {
    public static byte[] A03;
    public static String[] A04 = {"ZVxUvK3AVi8zNScJhnmsLSS8hdN9xGDP", "Sae5o8laqnaebHn0b5geSb", "di4VUyGUb0d2J3QUghf3nDKNpnAqdf", "nECZWQbQBeThiHkpci6eDFW5ke8cOEa4", "rLBxaDDsQGVx7mkozrVDErjzNKQrb0tz", "A0mDb7f35yqHYU5MpyZzu", "exPti4GjcfqcVzI7iQU1DQBToqhmep4Y", "Dp89LAvAt"};
    public static final Parcelable.Creator<CommentFrame> CREATOR;
    public final String A00;
    public final String A01;
    public final String A02;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 61);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        byte[] bArr = {6, 10, 78, 79, 89, 73, 88, 67, 90, 94, 67, 69, 68, 23, 60, 38, 106, 103, 104, 97, 115, 103, 97, 99, 59, 58, 54, 52, 52};
        String[] strArr = A04;
        if (strArr[0].charAt(13) == strArr[3].charAt(13)) {
            throw new RuntimeException();
        }
        A04[5] = "50zzeDfdVqwFNgLXNKNlO";
        A03 = bArr;
    }

    static {
        A01();
        CREATOR = new C4100DO();
    }

    public CommentFrame(Parcel parcel) {
        super(A00(25, 4, 68));
        this.A01 = parcel.readString();
        this.A00 = parcel.readString();
        this.A02 = parcel.readString();
    }

    public CommentFrame(String str, String str2, String str3) {
        super(A00(25, 4, 68));
        this.A01 = str;
        this.A00 = str2;
        this.A02 = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CommentFrame commentFrame = (CommentFrame) obj;
        if (C4377Hx.A0g(this.A00, commentFrame.A00) && C4377Hx.A0g(this.A01, commentFrame.A01)) {
            boolean A0g = C4377Hx.A0g(this.A02, commentFrame.A02);
            if (A04[2].length() != 30) {
                throw new RuntimeException();
            }
            A04[4] = "6AjxNG6cPhdOIPoSxR67Sn9BDbBmgEKA";
            if (A0g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = 17 * 31;
        String str = this.A01;
        int result = str != null ? str.hashCode() : 0;
        int result2 = (i2 + result) * 31;
        String str2 = this.A00;
        int result3 = (result2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.A02;
        return result3 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame
    public final String toString() {
        return super.A00 + A00(14, 11, 59) + this.A01 + A00(0, 14, 23) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(super.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
