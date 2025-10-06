package com.facebook.ads.redexgen.p284X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import java.util.Arrays;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.5b */
/* loaded from: assets/audience_network.dex */
public class AsyncTaskC36525b extends AsyncTask<C36545d, Void, Drawable> {
    public static byte[] A03;
    public static String[] A04 = {"1BJo9noXfKND6AuvSNdcB1V3GCwIAiOG", "Zj7TA2K", "dGMOiNue98uIHvh7voSV0LAZFWXYzfEv", "CcnxrNYo5kyWzKS3XGCDqe4PQiCtH", "knheqnusZFI0swerek9wKwEDBcdWqhKt", "XjDOSOe9Ixcmw73z7hfuGI1aFjWKj", "M2ugdIZCKbhB2vBaVocVLhBvD0BsDTY5", "metH7Y2aXkNKgtpuuGKiPWqQd6SU"};
    public final InterfaceC36535c A00;
    public final C5371YA A01;
    public final boolean A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final Drawable A00(C36545d... c36545dArr) {
        if (!C4499K0.A02(this) && c36545dArr != null) {
            try {
                if (c36545dArr.length >= 1) {
                    String str = c36545dArr[0].A01;
                    String str2 = c36545dArr[0].A00;
                    Bitmap bitmap = null;
                    try {
                        bitmap = new C37026Q(this.A01).A0N(str, -1, -1);
                    } catch (Throwable th) {
                        this.A01.A07().A9M(A01(0, 7, 42), C37847x.A1V, new C37857y(th));
                    }
                    if (bitmap != null) {
                        return C5135UJ.A05(this.A01, bitmap, this.A02, str2);
                    }
                    return null;
                }
            } catch (Throwable th2) {
                C4499K0.A00(th2, this);
                return null;
            }
        }
        return null;
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 118);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{59, 57, 50, 57, 46, 53, Utf8.REPLACEMENT_BYTE};
    }

    static {
        A02();
    }

    public AsyncTaskC36525b(C5371YA c5371ya, InterfaceC36535c interfaceC36535c, boolean z) {
        this.A01 = c5371ya;
        this.A00 = interfaceC36535c;
        this.A02 = z;
    }

    public /* synthetic */ AsyncTaskC36525b(C5371YA c5371ya, InterfaceC36535c interfaceC36535c, boolean z, C5393YW c5393yw) {
        this(c5371ya, interfaceC36535c, z);
    }

    private final void A03(Drawable drawable) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.ABY(drawable);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Drawable doInBackground(C36545d[] c36545dArr) {
        if (C4499K0.A02(this)) {
            return null;
        }
        try {
            return A00(c36545dArr);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Drawable drawable) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A03(drawable);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            String[] strArr = A04;
            if (strArr[0].charAt(5) != strArr[4].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[1] = "H4qVqfS";
            strArr2[7] = "3NPSPTmKkS9byZNXvPXu57LevjUG";
        }
    }
}
