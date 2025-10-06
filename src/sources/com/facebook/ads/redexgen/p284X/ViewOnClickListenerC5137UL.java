package com.facebook.ads.redexgen.p284X;

import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import java.util.Arrays;
import java.util.Map;
import kotlin.p433io.encoding.Base64;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.UL */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC5137UL implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener, InterfaceC37507P {
    public static byte[] A02;
    public final C5371YA A00;
    public final /* synthetic */ C5135UJ A01;

    static {
        A03();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 59);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A02 = new byte[]{43, 14, 74, 9, 11, 4, 4, 5, 30, 74, 8, 15, 74, 9, 6, 3, 9, 1, 15, 14, 74, 8, 15, 12, 5, 24, 15, 74, 3, 30, 74, 3, 25, 74, 28, 3, 15, 29, 15, 14, 68, 66, 109, 104, 98, 106, 114, 33, 105, 96, 113, 113, 100, 111, 100, 101, 33, 117, 110, 110, 33, 103, 96, 114, 117, 47, 20, 16, 19, 39, 54, 59, 55, 60, 49, 55, 28, 55, 38, 37, Base64.padSymbol, 32, 57, 56, 25, 86, 2, 25, 3, 21, 30, 86, 18, 23, 2, 23, 86, 4, 19, 21, 25, 4, 18, 19, 18, 90, 86, 6, 26, 19, 23, 5, 19, 86, 19, 24, 5, 3, 4, 19, 86, 2, 25, 3, 21, 30, 86, 19, 0, 19, 24, 2, 5, 86, 4, 19, 23, 21, 30, 86, 2, 30, 19, 86, 23, 18, 86, 32, 31, 19, 1, 86, 20, 15, 86, 4, 19, 2, 3, 4, 24, 31, 24, 17, 86, 16, 23, 26, 5, 19, 86, 31, 16, 86, 15, 25, 3, 86, 31, 24, 2, 19, 4, 21, 19, 6, 2, 86, 2, 30, 19, 86, 19, 0, 19, 24, 2, 88, 33, 39, 60, 94, 68, 89};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C4582LN c4582ln;
        C5371YA c5371ya;
        C4582LN c4582ln2;
        C5371YA c5371ya2;
        C5371YA c5371ya3;
        C4582LN c4582ln3;
        C4582LN c4582ln4;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            c4582ln = this.A01.A0f;
            boolean A08 = c4582ln.A08();
            String A00 = A00(66, 17, 105);
            if (!A08) {
                Log.e(A00, A00(83, 115, 77));
            }
            c5371ya = this.A01.A0c;
            int A0G = C4403IP.A0G(c5371ya);
            if (A0G >= 0) {
                c4582ln3 = this.A01.A0f;
                if (c4582ln3.A03() < A0G) {
                    c4582ln4 = this.A01.A0f;
                    if (c4582ln4.A07()) {
                        Log.e(A00, A00(41, 25, 58));
                        return;
                    } else {
                        Log.e(A00, A00(0, 41, 81));
                        return;
                    }
                }
            }
            c4582ln2 = this.A01.A0f;
            c5371ya2 = this.A01.A0c;
            if (c4582ln2.A09(c5371ya2)) {
                if (this.A01.A0a != null) {
                    this.A01.A0a.A0N(A01());
                    return;
                }
                return;
            }
            c5371ya3 = this.A01.A0c;
            if (!C4403IP.A1I(c5371ya3)) {
                A05(A01());
                return;
            }
            if (this.A01.A0a != null) {
                this.A01.A0a.A0Q(A01());
            }
            C4551Ks.A00(new DialogInterfaceOnClickListenerC4440J0(this), new DialogInterfaceOnClickListenerC4441J1(this), ActivityUtils.A00());
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }

    public ViewOnClickListenerC5137UL(C5135UJ c5135uj, C5371YA c5371ya) {
        this.A01 = c5135uj;
        this.A00 = c5371ya;
    }

    public /* synthetic */ ViewOnClickListenerC5137UL(C5135UJ c5135uj, C5371YA c5371ya, C5146UU c5146uu) {
        this(c5135uj, c5371ya);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> A01() {
        C4906Qb c4906Qb;
        C4582LN c4582ln;
        EnumC4447J7 enumC4447J7;
        boolean z;
        boolean z2;
        EnumC4447J7 enumC4447J72;
        C4704NL c4704nl = new C4704NL();
        c4906Qb = this.A01.A0R;
        C4704NL A03 = c4704nl.A03(c4906Qb);
        c4582ln = this.A01.A0f;
        Map<String, String> A05 = A03.A02(c4582ln).A05();
        enumC4447J7 = this.A01.A0I;
        if (enumC4447J7 != null) {
            enumC4447J72 = this.A01.A0I;
            A05.put(A00(201, 3, 11), String.valueOf(enumC4447J72.A04()));
        }
        z = this.A01.A0W;
        if (z) {
            z2 = this.A01.A0W;
            A05.put(A00(Opcodes.IFNULL, 3, 116), String.valueOf(z2));
        }
        return A05;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05(Map<String, String> extraData) {
        if (this.A01.A0a != null) {
            this.A01.A0a.A0M(extraData);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37507P
    public final C5371YA A5p() {
        return this.A00;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        View view2;
        C4702NJ c4702nj;
        C4702NJ c4702nj2;
        View view3;
        View view4;
        C4702NJ c4702nj3;
        C4702NJ c4702nj4;
        view2 = this.A01.A04;
        if (view2 != null) {
            c4702nj = this.A01.A0L;
            if (c4702nj != null) {
                c4702nj2 = this.A01.A0L;
                view3 = this.A01.A04;
                int width = view3.getWidth();
                view4 = this.A01.A04;
                c4702nj2.setBounds(0, 0, width, view4.getHeight());
                c4702nj3 = this.A01.A0L;
                c4702nj4 = this.A01.A0L;
                c4702nj3.A0D(!c4702nj4.A0E());
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C4582LN c4582ln;
        C5371YA c5371ya;
        View view2;
        View.OnTouchListener onTouchListener;
        View.OnTouchListener onTouchListener2;
        c4582ln = this.A01.A0f;
        c5371ya = this.A01.A0c;
        view2 = this.A01.A04;
        c4582ln.A06(c5371ya, motionEvent, view2, view);
        onTouchListener = this.A01.A02;
        if (onTouchListener != null) {
            onTouchListener2 = this.A01.A02;
            if (onTouchListener2.onTouch(view, motionEvent)) {
                return true;
            }
        }
        return false;
    }
}
