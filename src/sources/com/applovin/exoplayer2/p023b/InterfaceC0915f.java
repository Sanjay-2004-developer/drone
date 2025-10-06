package com.applovin.exoplayer2.p023b;

import com.applovin.exoplayer2.p063l.C1392ai;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.applovin.exoplayer2.b.f */
/* loaded from: classes.dex */
public interface InterfaceC0915f {

    /* renamed from: jO */
    public static final ByteBuffer f1985jO = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* renamed from: Y */
    void mo2923Y();

    /* renamed from: a */
    a mo2924a(a aVar) throws b;

    /* renamed from: cR */
    boolean mo2925cR();

    /* renamed from: d */
    void mo2926d(ByteBuffer byteBuffer);

    /* renamed from: dG */
    void mo2927dG();

    /* renamed from: dH */
    ByteBuffer mo2928dH();

    /* renamed from: dI */
    void mo2929dI();

    boolean isActive();

    /* renamed from: com.applovin.exoplayer2.b.f$a */
    public static final class a {

        /* renamed from: jP */
        public static final a f1986jP = new a(-1, -1, -1);

        /* renamed from: dL */
        public final int f1987dL;

        /* renamed from: dM */
        public final int f1988dM;

        /* renamed from: jQ */
        public final int f1989jQ;

        /* renamed from: jR */
        public final int f1990jR;

        public a(int i2, int i3, int i4) {
            this.f1988dM = i2;
            this.f1987dL = i3;
            this.f1989jQ = i4;
            this.f1990jR = C1392ai.m5904fJ(i4) ? C1392ai.m5847P(i4, i3) : -1;
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f1988dM + ", channelCount=" + this.f1987dL + ", encoding=" + this.f1989jQ + AbstractJsonLexerKt.END_LIST;
        }
    }

    /* renamed from: com.applovin.exoplayer2.b.f$b */
    public static final class b extends Exception {
        public b(a aVar) {
            super("Unhandled format: " + aVar);
        }
    }
}
