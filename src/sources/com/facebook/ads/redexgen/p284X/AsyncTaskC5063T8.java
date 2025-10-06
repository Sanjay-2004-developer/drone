package com.facebook.ads.redexgen.p284X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.T8 */
/* loaded from: assets/audience_network.dex */
public final class AsyncTaskC5063T8 extends AsyncTask<String, Void, Bitmap[]> implements InterfaceC37507P {
    public static byte[] A0A;
    public static String[] A0B = {"Y", "r8ye64eLoQHeOJVpmB1uxWw1zCCHhuzX", "pvZIfONmKv3cVbimQPa9", "RLgA2SApOIsDDawooMs2KL5D8ZiCWoW1", "kM6akDIqkvY", "0vJdyNO9qrz2JF8Kt31GcmRDql8haFQB", "b8N1ZLVb0I2QrMIKflin5UtA7D7V4D", "X"};
    public int A00;
    public int A01;
    public InterfaceC4703NK A02;
    public boolean A03;
    public final int A04;
    public final int A05;
    public final WeakReference<C4701NI> A06;
    public final WeakReference<C5371YA> A07;
    public final WeakReference<ImageView> A08;
    public final WeakReference<ViewGroup> A09;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0A, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 48);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A0A = new byte[]{-89, -91, -82, -91, -78, -87, -93};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final Bitmap[] A03(String... strArr) {
        if (C4499K0.A02(this)) {
            return null;
        }
        try {
            String str = strArr[0];
            Bitmap bitmap = null;
            Bitmap bitmap2 = null;
            C5371YA c5371ya = this.A07.get();
            if (c5371ya == null) {
                return new Bitmap[]{null, null};
            }
            try {
                bitmap = new C37026Q(c5371ya).A0N(str, this.A00, this.A01);
                if (bitmap != null && !this.A03) {
                    bitmap2 = C4597Lc.A01(c5371ya, bitmap, this.A04, this.A05);
                }
            } catch (Throwable th) {
                c5371ya.A07().A9M(A00(0, 7, 16), C37847x.A1V, new C37857y(th));
            }
            return new Bitmap[]{bitmap, bitmap2};
        } catch (Throwable th2) {
            C4499K0.A00(th2, this);
            return null;
        }
    }

    static {
        A01();
    }

    public AsyncTaskC5063T8(ViewGroup viewGroup, int i2, int i3, C5371YA c5371ya) {
        this.A03 = false;
        this.A00 = -1;
        this.A01 = -1;
        this.A07 = new WeakReference<>(c5371ya);
        this.A06 = null;
        this.A08 = null;
        this.A09 = new WeakReference<>(viewGroup);
        this.A04 = i2;
        this.A05 = i3;
    }

    public AsyncTaskC5063T8(ViewGroup viewGroup, C5371YA c5371ya) {
        this(viewGroup, 12, 16, c5371ya);
    }

    public AsyncTaskC5063T8(ImageView imageView, C5371YA c5371ya) {
        this.A03 = false;
        this.A00 = -1;
        this.A01 = -1;
        this.A07 = new WeakReference<>(c5371ya);
        this.A06 = null;
        this.A08 = new WeakReference<>(imageView);
        this.A09 = null;
        this.A04 = 0;
        this.A05 = 1;
    }

    public AsyncTaskC5063T8(C4701NI c4701ni, C5371YA c5371ya) {
        this.A03 = false;
        this.A00 = -1;
        this.A01 = -1;
        this.A07 = new WeakReference<>(c5371ya);
        this.A06 = new WeakReference<>(c4701ni);
        this.A08 = null;
        this.A09 = null;
        this.A04 = 12;
        this.A05 = 16;
    }

    private final void A02(Bitmap[] result) {
        C4701NI c4701ni;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            WeakReference<ImageView> weakReference = this.A08;
            if (weakReference != null) {
                ImageView imageView = weakReference.get();
                if (result[1] != null && !this.A03 && this.A04 != 0 && imageView != null) {
                    imageView.setImageBitmap(result[1]);
                    return;
                } else if (imageView != null) {
                    imageView.setImageBitmap(result[0]);
                }
            }
            WeakReference<C4701NI> weakReference2 = this.A06;
            if (weakReference2 != null && (c4701ni = weakReference2.get()) != null) {
                c4701ni.setImage(result[0], result[1]);
            }
            WeakReference<ViewGroup> weakReference3 = this.A09;
            if (weakReference3 != null && weakReference3.get() != null && result[1] != null) {
                C4590LV.A0S(this.A09.get(), new BitmapDrawable(this.A07.get().getResources(), result[1]));
            }
            InterfaceC4703NK interfaceC4703NK = this.A02;
            if (interfaceC4703NK != null) {
                interfaceC4703NK.ABX(result[0] != null);
            }
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    public final AsyncTaskC5063T8 A04() {
        this.A00 = -1;
        this.A01 = -1;
        return this;
    }

    public final AsyncTaskC5063T8 A05(int i2, int i3) {
        this.A00 = i2;
        this.A01 = i3;
        return this;
    }

    public final AsyncTaskC5063T8 A06(InterfaceC4703NK interfaceC4703NK) {
        this.A02 = interfaceC4703NK;
        return this;
    }

    public final void A07(String str) {
        if (TextUtils.isEmpty(str)) {
            InterfaceC4703NK interfaceC4703NK = this.A02;
            if (interfaceC4703NK != null) {
                interfaceC4703NK.ABX(false);
                return;
            }
            return;
        }
        executeOnExecutor(ExecutorC4595La.A06, str);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37507P
    public final C5371YA A5p() {
        return this.A07.get();
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Bitmap[] doInBackground(String[] strArr) {
        if (C4499K0.A02(this)) {
            return null;
        }
        try {
            return A03(strArr);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Bitmap[] bitmapArr) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            A02(bitmapArr);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
            String[] strArr = A0B;
            if (strArr[0].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0B;
            strArr2[0] = "X";
            strArr2[7] = "y";
        }
    }
}
