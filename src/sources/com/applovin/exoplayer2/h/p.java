package com.applovin.exoplayer2.h;

import android.os.Handler;
import com.applovin.exoplayer2.ba;
import java.io.IOException;

/* loaded from: classes.dex */
public interface p {

    /* renamed from: com.applovin.exoplayer2.h.p$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static ba $default$lb(p _this) {
            return null;
        }

        public static boolean $default$lc(p _this) {
            return true;
        }
    }

    public interface b {
        void onSourceInfoRefreshed(p pVar, ba baVar);
    }

    n a(a aVar, com.applovin.exoplayer2.k.b bVar, long j2);

    void a(Handler handler, q qVar);

    void a(b bVar);

    void a(b bVar, com.applovin.exoplayer2.k.aa aaVar);

    void a(q qVar);

    void b(Handler handler, com.applovin.exoplayer2.d.g gVar);

    void b(b bVar);

    void c(b bVar);

    void f(com.applovin.exoplayer2.d.g gVar);

    void f(n nVar);

    void kS() throws IOException;

    com.applovin.exoplayer2.ab kZ();

    ba lb();

    boolean lc();

    public static final class a extends o {
        public a(Object obj) {
            super(obj);
        }

        public a(Object obj, long j2, int i2) {
            super(obj, j2, i2);
        }

        public a(Object obj, int i2, int i3, long j2) {
            super(obj, i2, i3, j2);
        }

        public a(o oVar) {
            super(oVar);
        }

        @Override // com.applovin.exoplayer2.h.o
        /* renamed from: H, reason: merged with bridge method [inline-methods] */
        public a G(Object obj) {
            return new a(super.G(obj));
        }
    }
}
