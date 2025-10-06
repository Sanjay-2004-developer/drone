package p441p;

import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.mediationsdk.IronSource;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\b"}, m29324d2 = {"Lp/a;", "", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "adUnit", "Lcom/ironsource/environment/globaldata/a$a;", "a", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: p.a */
/* loaded from: classes4.dex */
public final class C8901a {

    /* renamed from: a */
    public static final C8901a f25133a = new C8901a();

    @Metadata(m29325k = 3, m29326mv = {1, 8, 0}, m29328xi = 48)
    /* renamed from: p.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f25134a;

        static {
            int[] iArr = new int[IronSource.AD_UNIT.values().length];
            try {
                iArr[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IronSource.AD_UNIT.OFFERWALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f25134a = iArr;
        }
    }

    private C8901a() {
    }

    @JvmStatic
    /* renamed from: a */
    public static final C6894a.a m29405a(IronSource.AD_UNIT adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        int i2 = a.f25134a[adUnit.ordinal()];
        if (i2 == 1) {
            return C6894a.a.REWARDED_VIDEO;
        }
        if (i2 == 2) {
            return C6894a.a.INTERSTITIAL;
        }
        if (i2 == 3) {
            return C6894a.a.BANNER;
        }
        if (i2 == 4) {
            return C6894a.a.OFFERWALL;
        }
        if (i2 == 5) {
            return C6894a.a.NATIVE_AD;
        }
        throw new NoWhenBranchMatchedException();
    }
}
