package com.applovin.exoplayer2.p051i;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.p063l.C1383a;

/* renamed from: com.applovin.exoplayer2.i.a */
/* loaded from: classes.dex */
public final class C1289a implements InterfaceC1211g {

    /* renamed from: NV */
    public static final C1289a f4351NV = new a().m5205m("").m5204lU();

    /* renamed from: br */
    public static final InterfaceC1211g.a<C1289a> f4352br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.i.a$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            C1289a m5154z;
            m5154z = C1289a.m5154z(bundle);
            return m5154z;
        }
    };

    /* renamed from: NW */
    public final CharSequence f4353NW;

    /* renamed from: NX */
    public final Layout.Alignment f4354NX;

    /* renamed from: NY */
    public final Layout.Alignment f4355NY;

    /* renamed from: NZ */
    public final Bitmap f4356NZ;

    /* renamed from: Oa */
    public final float f4357Oa;

    /* renamed from: Ob */
    public final int f4358Ob;

    /* renamed from: Oc */
    public final int f4359Oc;

    /* renamed from: Od */
    public final float f4360Od;

    /* renamed from: Oe */
    public final int f4361Oe;

    /* renamed from: Of */
    public final float f4362Of;

    /* renamed from: Og */
    public final float f4363Og;

    /* renamed from: Oh */
    public final boolean f4364Oh;

    /* renamed from: Oi */
    public final int f4365Oi;

    /* renamed from: Oj */
    public final int f4366Oj;

    /* renamed from: Ok */
    public final float f4367Ok;

    /* renamed from: Ol */
    public final int f4368Ol;

    /* renamed from: Om */
    public final float f4369Om;

    private C1289a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f2, int i2, int i3, float f3, int i4, int i5, float f4, float f5, float f6, boolean z, int i6, int i7, float f7) {
        if (charSequence == null) {
            C1383a.checkNotNull(bitmap);
        } else {
            C1383a.checkArgument(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f4353NW = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f4353NW = charSequence.toString();
        } else {
            this.f4353NW = null;
        }
        this.f4354NX = alignment;
        this.f4355NY = alignment2;
        this.f4356NZ = bitmap;
        this.f4357Oa = f2;
        this.f4358Ob = i2;
        this.f4359Oc = i3;
        this.f4360Od = f3;
        this.f4361Oe = i4;
        this.f4362Of = f5;
        this.f4363Og = f6;
        this.f4364Oh = z;
        this.f4365Oi = i6;
        this.f4366Oj = i5;
        this.f4367Ok = f4;
        this.f4368Ol = i7;
        this.f4369Om = f7;
    }

    /* renamed from: lP */
    public a m5155lP() {
        return new a();
    }

    public boolean equals(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1289a c1289a = (C1289a) obj;
        return TextUtils.equals(this.f4353NW, c1289a.f4353NW) && this.f4354NX == c1289a.f4354NX && this.f4355NY == c1289a.f4355NY && ((bitmap = this.f4356NZ) != null ? !((bitmap2 = c1289a.f4356NZ) == null || !bitmap.sameAs(bitmap2)) : c1289a.f4356NZ == null) && this.f4357Oa == c1289a.f4357Oa && this.f4358Ob == c1289a.f4358Ob && this.f4359Oc == c1289a.f4359Oc && this.f4360Od == c1289a.f4360Od && this.f4361Oe == c1289a.f4361Oe && this.f4362Of == c1289a.f4362Of && this.f4363Og == c1289a.f4363Og && this.f4364Oh == c1289a.f4364Oh && this.f4365Oi == c1289a.f4365Oi && this.f4366Oj == c1289a.f4366Oj && this.f4367Ok == c1289a.f4367Ok && this.f4368Ol == c1289a.f4368Ol && this.f4369Om == c1289a.f4369Om;
    }

    public int hashCode() {
        return Objects.hashCode(this.f4353NW, this.f4354NX, this.f4355NY, this.f4356NZ, Float.valueOf(this.f4357Oa), Integer.valueOf(this.f4358Ob), Integer.valueOf(this.f4359Oc), Float.valueOf(this.f4360Od), Integer.valueOf(this.f4361Oe), Float.valueOf(this.f4362Of), Float.valueOf(this.f4363Og), Boolean.valueOf(this.f4364Oh), Integer.valueOf(this.f4365Oi), Integer.valueOf(this.f4366Oj), Float.valueOf(this.f4367Ok), Integer.valueOf(this.f4368Ol), Float.valueOf(this.f4369Om));
    }

    /* renamed from: com.applovin.exoplayer2.i.a$a */
    public static final class a {

        /* renamed from: NW */
        private CharSequence f4396NW;

        /* renamed from: NX */
        private Layout.Alignment f4397NX;

        /* renamed from: NY */
        private Layout.Alignment f4398NY;

        /* renamed from: NZ */
        private Bitmap f4399NZ;

        /* renamed from: Oa */
        private float f4400Oa;

        /* renamed from: Ob */
        private int f4401Ob;

        /* renamed from: Oc */
        private int f4402Oc;

        /* renamed from: Od */
        private float f4403Od;

        /* renamed from: Oe */
        private int f4404Oe;

        /* renamed from: Of */
        private float f4405Of;

        /* renamed from: Og */
        private float f4406Og;

        /* renamed from: Oh */
        private boolean f4407Oh;

        /* renamed from: Oi */
        private int f4408Oi;

        /* renamed from: Oj */
        private int f4409Oj;

        /* renamed from: Ok */
        private float f4410Ok;

        /* renamed from: Ol */
        private int f4411Ol;

        /* renamed from: Om */
        private float f4412Om;

        public a() {
            this.f4396NW = null;
            this.f4399NZ = null;
            this.f4397NX = null;
            this.f4398NY = null;
            this.f4400Oa = -3.4028235E38f;
            this.f4401Ob = Integer.MIN_VALUE;
            this.f4402Oc = Integer.MIN_VALUE;
            this.f4403Od = -3.4028235E38f;
            this.f4404Oe = Integer.MIN_VALUE;
            this.f4409Oj = Integer.MIN_VALUE;
            this.f4410Ok = -3.4028235E38f;
            this.f4405Of = -3.4028235E38f;
            this.f4406Og = -3.4028235E38f;
            this.f4407Oh = false;
            this.f4408Oi = ViewCompat.MEASURED_STATE_MASK;
            this.f4411Ol = Integer.MIN_VALUE;
        }

        private a(C1289a c1289a) {
            this.f4396NW = c1289a.f4353NW;
            this.f4399NZ = c1289a.f4356NZ;
            this.f4397NX = c1289a.f4354NX;
            this.f4398NY = c1289a.f4355NY;
            this.f4400Oa = c1289a.f4357Oa;
            this.f4401Ob = c1289a.f4358Ob;
            this.f4402Oc = c1289a.f4359Oc;
            this.f4403Od = c1289a.f4360Od;
            this.f4404Oe = c1289a.f4361Oe;
            this.f4409Oj = c1289a.f4366Oj;
            this.f4410Ok = c1289a.f4367Ok;
            this.f4405Of = c1289a.f4362Of;
            this.f4406Og = c1289a.f4363Og;
            this.f4407Oh = c1289a.f4364Oh;
            this.f4408Oi = c1289a.f4365Oi;
            this.f4411Ol = c1289a.f4368Ol;
            this.f4412Om = c1289a.f4369Om;
        }

        /* renamed from: m */
        public a m5205m(CharSequence charSequence) {
            this.f4396NW = charSequence;
            return this;
        }

        /* renamed from: lQ */
        public CharSequence m5200lQ() {
            return this.f4396NW;
        }

        /* renamed from: a */
        public a m5191a(Bitmap bitmap) {
            this.f4399NZ = bitmap;
            return this;
        }

        /* renamed from: a */
        public a m5192a(Layout.Alignment alignment) {
            this.f4397NX = alignment;
            return this;
        }

        /* renamed from: b */
        public a m5194b(Layout.Alignment alignment) {
            this.f4398NY = alignment;
            return this;
        }

        /* renamed from: b */
        public a m5193b(float f2, int i2) {
            this.f4400Oa = f2;
            this.f4401Ob = i2;
            return this;
        }

        /* renamed from: ef */
        public a m5196ef(int i2) {
            this.f4402Oc = i2;
            return this;
        }

        /* renamed from: lR */
        public int m5201lR() {
            return this.f4402Oc;
        }

        /* renamed from: o */
        public a m5206o(float f2) {
            this.f4403Od = f2;
            return this;
        }

        /* renamed from: eg */
        public a m5197eg(int i2) {
            this.f4404Oe = i2;
            return this;
        }

        /* renamed from: lS */
        public int m5202lS() {
            return this.f4404Oe;
        }

        /* renamed from: c */
        public a m5195c(float f2, int i2) {
            this.f4410Ok = f2;
            this.f4409Oj = i2;
            return this;
        }

        /* renamed from: p */
        public a m5207p(float f2) {
            this.f4405Of = f2;
            return this;
        }

        /* renamed from: q */
        public a m5208q(float f2) {
            this.f4406Og = f2;
            return this;
        }

        /* renamed from: eh */
        public a m5198eh(int i2) {
            this.f4408Oi = i2;
            this.f4407Oh = true;
            return this;
        }

        /* renamed from: lT */
        public a m5203lT() {
            this.f4407Oh = false;
            return this;
        }

        /* renamed from: ei */
        public a m5199ei(int i2) {
            this.f4411Ol = i2;
            return this;
        }

        /* renamed from: r */
        public a m5209r(float f2) {
            this.f4412Om = f2;
            return this;
        }

        /* renamed from: lU */
        public C1289a m5204lU() {
            return new C1289a(this.f4396NW, this.f4397NX, this.f4398NY, this.f4399NZ, this.f4400Oa, this.f4401Ob, this.f4402Oc, this.f4403Od, this.f4404Oe, this.f4409Oj, this.f4410Ok, this.f4405Of, this.f4406Og, this.f4407Oh, this.f4408Oi, this.f4411Ol, this.f4412Om);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z */
    public static final C1289a m5154z(Bundle bundle) {
        a aVar = new a();
        CharSequence charSequence = bundle.getCharSequence(m5153t(0));
        if (charSequence != null) {
            aVar.m5205m(charSequence);
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(m5153t(1));
        if (alignment != null) {
            aVar.m5192a(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(m5153t(2));
        if (alignment2 != null) {
            aVar.m5194b(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(m5153t(3));
        if (bitmap != null) {
            aVar.m5191a(bitmap);
        }
        if (bundle.containsKey(m5153t(4)) && bundle.containsKey(m5153t(5))) {
            aVar.m5193b(bundle.getFloat(m5153t(4)), bundle.getInt(m5153t(5)));
        }
        if (bundle.containsKey(m5153t(6))) {
            aVar.m5196ef(bundle.getInt(m5153t(6)));
        }
        if (bundle.containsKey(m5153t(7))) {
            aVar.m5206o(bundle.getFloat(m5153t(7)));
        }
        if (bundle.containsKey(m5153t(8))) {
            aVar.m5197eg(bundle.getInt(m5153t(8)));
        }
        if (bundle.containsKey(m5153t(10)) && bundle.containsKey(m5153t(9))) {
            aVar.m5195c(bundle.getFloat(m5153t(10)), bundle.getInt(m5153t(9)));
        }
        if (bundle.containsKey(m5153t(11))) {
            aVar.m5207p(bundle.getFloat(m5153t(11)));
        }
        if (bundle.containsKey(m5153t(12))) {
            aVar.m5208q(bundle.getFloat(m5153t(12)));
        }
        if (bundle.containsKey(m5153t(13))) {
            aVar.m5198eh(bundle.getInt(m5153t(13)));
        }
        if (!bundle.getBoolean(m5153t(14), false)) {
            aVar.m5203lT();
        }
        if (bundle.containsKey(m5153t(15))) {
            aVar.m5199ei(bundle.getInt(m5153t(15)));
        }
        if (bundle.containsKey(m5153t(16))) {
            aVar.m5209r(bundle.getFloat(m5153t(16)));
        }
        return aVar.m5204lU();
    }

    /* renamed from: t */
    private static String m5153t(int i2) {
        return Integer.toString(i2, 36);
    }
}
