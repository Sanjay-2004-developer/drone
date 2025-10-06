package com.applovin.exoplayer2.d;

import android.os.Looper;
import com.applovin.exoplayer2.d.f;
import com.applovin.exoplayer2.d.g;
import com.applovin.exoplayer2.d.h;
import com.applovin.exoplayer2.v;
import com.facebook.ads.AdError;

/* loaded from: classes.dex */
public interface h {
    public static final h ti;

    @Deprecated
    public static final h tj;

    public interface a {
        public static final a tk = new a() { // from class: com.applovin.exoplayer2.d.h$a$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.d.h.a
            public final void release() {
                h.a.CC.hK();
            }
        };

        /* renamed from: com.applovin.exoplayer2.d.h$a$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            static {
                a aVar = a.tk;
            }

            public static /* synthetic */ void hK() {
            }
        }

        void release();
    }

    a a(Looper looper, g.a aVar, v vVar);

    void aD();

    f b(Looper looper, g.a aVar, v vVar);

    int g(v vVar);

    void release();

    static {
        h hVar = new h() { // from class: com.applovin.exoplayer2.d.h.1
            @Override // com.applovin.exoplayer2.d.h
            public /* synthetic */ a a(Looper looper, g.a aVar, v vVar) {
                return CC.$default$a(this, looper, aVar, vVar);
            }

            @Override // com.applovin.exoplayer2.d.h
            public /* synthetic */ void aD() {
                CC.$default$aD(this);
            }

            @Override // com.applovin.exoplayer2.d.h
            public /* synthetic */ void release() {
                CC.$default$release(this);
            }

            @Override // com.applovin.exoplayer2.d.h
            public f b(Looper looper, g.a aVar, v vVar) {
                if (vVar.dC == null) {
                    return null;
                }
                return new l(new f.a(new t(1), AdError.MEDIAVIEW_MISSING_ERROR_CODE));
            }

            @Override // com.applovin.exoplayer2.d.h
            public int g(v vVar) {
                return vVar.dC != null ? 1 : 0;
            }
        };
        ti = hVar;
        tj = hVar;
    }

    /* renamed from: com.applovin.exoplayer2.d.h$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$aD(h _this) {
        }

        public static void $default$release(h _this) {
        }

        public static a $default$a(h _this, Looper looper, g.a aVar, v vVar) {
            return a.tk;
        }
    }
}
