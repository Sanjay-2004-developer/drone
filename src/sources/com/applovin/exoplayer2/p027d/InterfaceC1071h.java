package com.applovin.exoplayer2.p027d;

import android.os.Looper;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p027d.InterfaceC1069f;
import com.applovin.exoplayer2.p027d.InterfaceC1070g;
import com.applovin.exoplayer2.p027d.InterfaceC1071h;
import com.facebook.ads.AdError;

/* renamed from: com.applovin.exoplayer2.d.h */
/* loaded from: classes.dex */
public interface InterfaceC1071h {

    /* renamed from: ti */
    public static final InterfaceC1071h f2697ti;

    /* renamed from: tj */
    @Deprecated
    public static final InterfaceC1071h f2698tj;

    /* renamed from: com.applovin.exoplayer2.d.h$a */
    public interface a {

        /* renamed from: tk */
        public static final a f2699tk = new a() { // from class: com.applovin.exoplayer2.d.h$a$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.p027d.InterfaceC1071h.a
            public final void release() {
                InterfaceC1071h.a.CC.m3759hK();
            }
        };

        /* renamed from: com.applovin.exoplayer2.d.h$a$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            static {
                a aVar = a.f2699tk;
            }

            /* renamed from: hK */
            public static /* synthetic */ void m3759hK() {
            }
        }

        void release();
    }

    /* renamed from: a */
    a mo3716a(Looper looper, InterfaceC1070g.a aVar, C1468v c1468v);

    /* renamed from: aD */
    void mo3718aD();

    /* renamed from: b */
    InterfaceC1069f mo3719b(Looper looper, InterfaceC1070g.a aVar, C1468v c1468v);

    /* renamed from: g */
    int mo3720g(C1468v c1468v);

    void release();

    static {
        InterfaceC1071h interfaceC1071h = new InterfaceC1071h() { // from class: com.applovin.exoplayer2.d.h.1
            @Override // com.applovin.exoplayer2.p027d.InterfaceC1071h
            /* renamed from: a */
            public /* synthetic */ a mo3716a(Looper looper, InterfaceC1070g.a aVar, C1468v c1468v) {
                return CC.$default$a(this, looper, aVar, c1468v);
            }

            @Override // com.applovin.exoplayer2.p027d.InterfaceC1071h
            /* renamed from: aD */
            public /* synthetic */ void mo3718aD() {
                CC.$default$aD(this);
            }

            @Override // com.applovin.exoplayer2.p027d.InterfaceC1071h
            public /* synthetic */ void release() {
                CC.$default$release(this);
            }

            @Override // com.applovin.exoplayer2.p027d.InterfaceC1071h
            /* renamed from: b */
            public InterfaceC1069f mo3719b(Looper looper, InterfaceC1070g.a aVar, C1468v c1468v) {
                if (c1468v.f5511dC == null) {
                    return null;
                }
                return new C1075l(new InterfaceC1069f.a(new C1083t(1), AdError.MEDIAVIEW_MISSING_ERROR_CODE));
            }

            @Override // com.applovin.exoplayer2.p027d.InterfaceC1071h
            /* renamed from: g */
            public int mo3720g(C1468v c1468v) {
                return c1468v.f5511dC != null ? 1 : 0;
            }
        };
        f2697ti = interfaceC1071h;
        f2698tj = interfaceC1071h;
    }

    /* renamed from: com.applovin.exoplayer2.d.h$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$aD(InterfaceC1071h _this) {
        }

        public static void $default$release(InterfaceC1071h _this) {
        }

        public static a $default$a(InterfaceC1071h _this, Looper looper, InterfaceC1070g.a aVar, C1468v c1468v) {
            return a.f2699tk;
        }
    }
}
