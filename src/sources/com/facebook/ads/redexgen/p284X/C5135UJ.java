package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.ads.AdSettings;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.InterfaceC3292Ad;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.internal.api.AdNativeComponentView;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.api.NativeAdImageApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.lang.ref.WeakReference;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.WeakHashMap;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.UJ */
/* loaded from: assets/audience_network.dex */
public final class C5135UJ implements InterfaceC3292Ad, NativeAdBaseApi, Repairable, InterfaceC4452JC {
    public static C37026Q A0k;
    public static byte[] A0l;
    public static String[] A0m = {"Bl7Z7O36thNMsAQG86cT5hXAswukL2TU", "w0l3kgVUfrf8f1EzcfbBJ9JqF1JIQyF1", "3FYeVZ4P9Hva0brxRfDXnSutu97odoaf", "TkemScCQ72wM3yeu7V5OcaIZTlgQuG0T", "aV5nfdXEnoj7uvLi", "brDFWAS69jf159nGVdOYVvf", "WGIwYSb5Wjcv", "W7skGFSknqdZoaqu210O1mF"};
    public static final String A0n;
    public static final WeakHashMap<View, WeakReference<C5135UJ>> A0o;
    public long A00;
    public Drawable A01;
    public View.OnTouchListener A02;
    public View A03;
    public View A04;
    public View A05;
    public View A06;
    public NativeAdLayout A07;
    public EnumC337010 A08;
    public C5515aX A09;
    public C4186Eo A0A;
    public C5484a2 A0B;
    public C37086W A0C;
    public C38038G A0D;
    public EnumC4438Iy A0E;
    public ViewOnClickListenerC5137UL A0F;
    public InterfaceC5134UI A0G;
    public C4446J6 A0H;
    public EnumC4447J7 A0I;
    public EnumC4459JL A0J;
    public C4642ML A0K;
    public C4702NJ A0L;
    public C4788Oh A0M;
    public C4827PK A0N;
    public AbstractC4905Qa A0O;
    public AbstractC4905Qa A0P;
    public C4906Qb A0Q;
    public C4906Qb A0R;
    public String A0S;
    public String A0T;
    public WeakReference<C5417Yu> A0U;
    public WeakReference<AbstractC4905Qa> A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public C5525ah A0a;
    public final C37026Q A0b;
    public final C5371YA A0c;
    public final InterfaceC4443J3 A0d;
    public final C4454JE A0e;
    public final C4582LN A0f;
    public final String A0g;
    public final String A0h;
    public final List<View> A0i;
    public volatile boolean A0j;

    public static String A0W(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0l, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 40);
        }
        return new String(copyOfRange);
    }

    public static void A0d() {
        A0l = new byte[]{86, -112, -100, -107, -108, -88, -91, -90, -86, -43, -38, -85, -92, -75, -27, -76, -77, -77, -70, -29, -25, -36, 11, 12, -33, -33, -36, 8, -34, 125, -96, 92, -86, -85, -80, 92, -88, -85, -99, -96, -95, -96, -67, -32, -48, -31, -23, -20, -24, -35, -16, -31, -100, -93, -95, -17, -93, -100, -27, -17, -100, -22, -21, -16, -100, -35, -100, -22, -35, -16, -27, -14, -31, -100, -35, -32, -105, -109, -110, -58, -75, -70, -74, -65, -76, -74, -97, -74, -59, -56, -64, -61, -68, -83, -56, -48, -45, -52, -53, -121, -37, -42, -121, -45, -42, -56, -53, -121, -76, -52, -53, -48, -56, -107, -96, -69, -61, -58, -65, -66, 122, -50, -55, 122, -55, -68, -50, -69, -61, -56, 122, -50, -65, -57, -54, -58, -69, -50, -65, 122, -93, -98, 122, -64, -52, -55, -57, 122, -68, -61, -66, 122, -54, -69, -45, -58, -55, -69, -66, 122, -127, Byte.MAX_VALUE, -51, -127, -79, -42, -36, -51, -38, -42, -55, -44, -120, -51, -38, -38, -41, -38, -106, 114, -47, -10, -2, -23, -12, -15, -20, -88, -5, -19, -4, -88, -9, -18, -88, -21, -12, -15, -21, -13, -23, -22, -12, -19, -88, -2, -15, -19, -1, -5, -73, -49, -50, -45, -53, -64, -45, -49, -31, -118, -48, -39, -36, -118, -45, -51, -39, -40, -118, -45, -35, -118, -45, -35, -118, -41, -45, -35, -35, -45, -40, -47, -104, -71, -47, -48, -43, -51, -62, -43, -47, -29, -116, -43, -33, -116, -39, -43, -33, -33, -43, -38, -45, -102, -117, -77, -79, -78, 94, -82, -80, -83, -76, -89, -94, -93, 94, -97, 94, -108, -89, -93, -75, -49, -30, -11, -22, -9, -26, -95, -62, -27, -95, -8, -30, -12, -95, -30, -19, -13, -26, -30, -27, -6, -95, -13, -26, -24, -22, -12, -11, -26, -13, -26, -27, -95, -8, -22, -11, -23, -95, -30, -95, -41, -22, -26, -8, -81, -95, -62, -10, -11, -16, -95, -10, -17, -13, -26, -24, -22, -12, -11, -26, -13, -22, -17, -24, -95, -30, -17, -27, -95, -15, -13, -16, -28, -26, -26, -27, -22, -17, -24, -81, -115, -96, -77, -88, -75, -92, 95, -96, -93, 95, -93, -92, -78, -77, -79, -82, -72, -92, -93, -40, -21, -2, -13, 0, -17, -86, -21, -18, -86, -10, -7, -21, -18, -86, -4, -17, -5, -1, -17, -3, -2, -17, -18, -115, -96, -100, -82, 87, -104, -93, -87, -100, -104, -101, -80, 87, -87, -100, -98, -96, -86, -85, -100, -87, -100, -101, 87, -82, -96, -85, -97, 87, -104, 87, -123, -104, -85, -96, -83, -100, 120, -101, 101, 87, 120, -84, -85, -90, 87, -84, -91, -87, -100, -98, -96, -86, -85, -100, -87, -96, -91, -98, 87, -104, -91, -101, 87, -89, -87, -90, -102, -100, -100, -101, -96, -91, -98, 101, -58, -39, -43, -25, -112, -34, -33, -28, -112, -30, -43, -41, -39, -29, -28, -43, -30, -43, -44, -112, -25, -39, -28, -40, -112, -28, -40, -39, -29, -112, -66, -47, -28, -39, -26, -43, -79, -44, -104, -101, 87, -92, -100, -101, -96, -104, 87, -85, -80, -89, -100, 87, -96, -86, 87, -91, -90, -85, 87, -86, -84, -89, -89, -90, -87, -85, -100, -101, 101, -116, -101, -108, -109, -108, -94, -93, -95, -98, -88, -94, -91, -105, -102, 119, -102, 7, 10, -4, -1, -36, -1, -61, -60, -69, -2, -4, 7, 7, 0, -1, -69, 8, 10, 13, 0, -69, 15, 3, -4, 9, -69, 10, 9, -2, 0, -17, -30, -11, -22, -9, -26};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0f(View view, View view2, List<View> list, boolean z) {
        InterfaceC5134UI interfaceC5134UI;
        if (!A0q()) {
            this.A0c.A0E().AEN();
        }
        if (view == null) {
            String A0W = A0W(264, 19, 22);
            if (!A0q()) {
                this.A0c.A0E().AEM(A0W);
            }
            throw new IllegalArgumentException(A0W);
        }
        if (list == null || list.size() == 0) {
            String A0W2 = A0W(Opcodes.GETFIELD, 30, 96);
            if (!A0q()) {
                this.A0c.A0E().AEM(A0W2);
            }
            throw new IllegalArgumentException(A0W2);
        }
        C5525ah A0C = A0C();
        if (A0C == null) {
            String A0W3 = A0W(29, 13, 20);
            if (!A0q()) {
                this.A0c.A0E().AEM(A0W3);
            }
            Log.e(A0n, A0W3);
            C4455JG c4455jg = new C4455JG(AdErrorType.NATIVE_AD_IS_NOT_LOADED, A0W3);
            A11().A0E().A2i(C4581LM.A01(this.A00), c4455jg.A03().getErrorCode(), c4455jg.A04());
            if (!C4403IP.A2B(this.A0c) || (interfaceC5134UI = this.A0G) == null) {
                return;
            }
            interfaceC5134UI.ABH(c4455jg);
            return;
        }
        String str = this.A0T;
        boolean z2 = view instanceof FrameLayout;
        String[] strArr = A0m;
        if (strArr[7].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0m;
        strArr2[0] = "EctJGKY0XxsuqG0UQd3u1zsk6i1LiKEB";
        strArr2[2] = "xfmrtxxFdZMJNwdY4ICwqytBKlocc6OO";
        if (z2 && str != null) {
            A0g((FrameLayout) view, str);
        }
        NativeAdLayout nativeAdLayout = this.A07;
        if (nativeAdLayout != null) {
            ((C5400Yd) nativeAdLayout.getNativeAdLayoutApi()).A02();
        }
        C5417Yu c5417Yu = this.A0U.get();
        if (c5417Yu != null && A0C.A08() == 1) {
            c5417Yu.A03(EnumC4598Ld.AN_INFO_ICON);
        }
        if (view2 == null) {
            if (this.A0J == EnumC4459JL.A05) {
                AdErrorType adErrorType = AdErrorType.NO_MEDIAVIEW_IN_NATIVEAD;
                String A0W4 = A0W(243, 21, 68);
                C4455JG c4455jg2 = new C4455JG(adErrorType, A0W4);
                A11().A0E().A2i(C4581LM.A01(this.A00), c4455jg2.A03().getErrorCode(), c4455jg2.A04());
                InterfaceC5134UI interfaceC5134UI2 = this.A0G;
                if (interfaceC5134UI2 != null) {
                    interfaceC5134UI2.ABH(c4455jg2);
                }
                if (AdInternalSettings.isDebugBuild()) {
                    Log.e(A0n, A0W4);
                    return;
                }
                return;
            }
            AdErrorType adErrorType2 = AdErrorType.NO_MEDIAVIEW_IN_NATIVEBANNERAD;
            String A0W5 = A0W(210, 33, 66);
            C4455JG c4455jg3 = new C4455JG(adErrorType2, A0W5);
            A11().A0E().A2i(C4581LM.A01(this.A00), c4455jg3.A03().getErrorCode(), c4455jg3.A04());
            InterfaceC5134UI interfaceC5134UI3 = this.A0G;
            if (interfaceC5134UI3 != null) {
                interfaceC5134UI3.ABH(c4455jg3);
            }
            if (AdInternalSettings.isDebugBuild()) {
                Log.e(A0n, A0W5);
                return;
            }
            return;
        }
        boolean z3 = (view2 instanceof AdNativeComponentView) && ((AdNativeComponentView) view2).getAdContentsView() != null;
        boolean z4 = z && (view2 instanceof ImageView);
        if (!z3 && !z4) {
            if (this.A0G != null) {
                C4455JG c4455jg4 = new C4455JG(AdErrorType.UNSUPPORTED_AD_ASSET_NATIVEAD, A0W(519, 31, 15));
                A11().A0E().A2i(C4581LM.A01(this.A00), c4455jg4.A03().getErrorCode(), c4455jg4.A04());
                this.A0G.ABH(c4455jg4);
                return;
            }
            return;
        }
        if (this.A04 != null) {
            Log.w(A0n, A0W(283, 80, 89));
            String[] strArr3 = A0m;
            if (strArr3[7].length() != strArr3[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr4 = A0m;
            strArr4[7] = "Yitqb4l5O5wHhToyiUZG328";
            strArr4[5] = "n4uNZUYEyoiQJdMJgH58rRy";
            unregisterView();
        }
        WeakHashMap<View, WeakReference<C5135UJ>> weakHashMap = A0o;
        if (weakHashMap.containsKey(view) && weakHashMap.get(view).get() != null) {
            Log.w(A0n, A0W(TTAdConstant.LANDING_PAGE_TYPE_CODE, 75, 15));
            weakHashMap.get(view).get().unregisterView();
        }
        this.A0F = new ViewOnClickListenerC5137UL(this, this.A0c, null);
        this.A04 = view;
        this.A06 = view2;
        if (view instanceof ViewGroup) {
            C4642ML c4642ml = new C4642ML(this.A0c, new C5141UP(this));
            this.A0K = c4642ml;
            ((ViewGroup) view).addView(c4642ml);
        }
        if (A0C.A0U()) {
            this.A0O = new C5140UO(this);
            C4906Qb c4906Qb = new C4906Qb(view, 1, new WeakReference(this.A0O), this.A0c);
            this.A0Q = c4906Qb;
            c4906Qb.A0Y(false);
            this.A0Q.A0X(A0C.A09());
            this.A0Q.A0U();
            this.A0c.A0E().AA9();
        }
        ArrayList arrayList = new ArrayList(list);
        View view3 = this.A05;
        if (view3 != null) {
            arrayList.add(view3);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            A1K((View) it.next());
        }
        int A00 = A00();
        this.A0P = new C5139UN(this, view2, z4, A0C);
        if (view2 instanceof AdNativeComponentView) {
            this.A03 = ((AdNativeComponentView) view2).getAdContentsView();
        } else {
            this.A03 = view2;
        }
        if (C4403IP.A1X(this.A0c)) {
            String A1B = A1B();
            InterfaceC4431Ir A0A = A11().A0A();
            View view4 = this.A03;
            if (A1B == null) {
                A1B = A0W(0, 0, 21);
            }
            A0A.AGB(view4, A1B, view4 instanceof C4849Pg, true);
        }
        C4906Qb c4906Qb2 = new C4906Qb(this.A03, A00, A03(), true, new WeakReference(this.A0P), this.A0c);
        this.A0R = c4906Qb2;
        c4906Qb2.A0Y(true ^ A0q());
        this.A0R.A0W(A01());
        this.A0R.A0X(A02());
        View view5 = this.A03;
        if (view5 instanceof C4692N9) {
            ((C4692N9) view5).A06(this.A0R);
        }
        C5515aX c5515aX = new C5515aX(this.A0c, new C5136UK(this, null), this.A0R, this.A0a);
        this.A09 = c5515aX;
        c5515aX.A0D(arrayList);
        A0o.put(view, new WeakReference<>(this));
        if (Build.VERSION.SDK_INT < 18 || !C4403IP.A12(this.A0c)) {
            return;
        }
        C4702NJ c4702nj = new C4702NJ();
        this.A0L = c4702nj;
        c4702nj.A0C(this.A0g);
        this.A0L.A0B(this.A0c.getPackageName());
        this.A0L.A0A(this.A0R);
        C5525ah c5525ah = this.A0a;
        if (c5525ah != null && c5525ah.A0E().A03() > 0) {
            C337212 A0E = this.A0a.A0E();
            this.A0L.A08(A0E.A03(), A0E.A04());
        }
        C38038G c38038g = this.A0D;
        if (c38038g != null) {
            this.A0L.A09(c38038g.A0C());
        } else {
            C4186Eo c4186Eo = this.A0A;
            if (c4186Eo != null && c4186Eo.A0G() != null) {
                this.A0L.A09(this.A0A.A0G().A0C());
            }
        }
        View view6 = this.A04;
        String[] strArr5 = A0m;
        if (strArr5[4].length() != strArr5[6].length()) {
            String[] strArr6 = A0m;
            strArr6[4] = "DFdj5aRKmThGOYGM";
            strArr6[6] = "4rU7VADNdisg";
            view6.getOverlay().add(this.A0L);
            return;
        }
        String[] strArr7 = A0m;
        strArr7[7] = "HovrQjOKGOU1glve9p8eAJs";
        strArr7[5] = "lnqkcQfVF9X2NaZpGo2NogE";
        view6.getOverlay().add(this.A0L);
    }

    static {
        A0d();
        A0n = C5135UJ.class.getSimpleName();
        A0o = new WeakHashMap<>();
    }

    public C5135UJ(Context context, String str, InterfaceC4443J3 interfaceC4443J3, boolean z) {
        this.A0h = UUID.randomUUID().toString();
        this.A0J = EnumC4459JL.A05;
        this.A0E = EnumC4438Iy.A04;
        this.A08 = EnumC337010.A03;
        this.A0U = new WeakReference<>(null);
        this.A0i = new ArrayList();
        this.A0f = new C4582LN();
        this.A0Z = false;
        this.A0Y = false;
        this.A00 = -1L;
        if (context instanceof C5371YA) {
            this.A0c = (C5371YA) context;
        } else if (!z) {
            this.A0c = C36415Q.A04(context);
        } else {
            this.A0c = C36415Q.A02(context);
        }
        this.A0c.A0H(this);
        this.A0g = str;
        this.A0d = interfaceC4443J3;
        C37026Q c37026q = A0k;
        if (c37026q != null) {
            this.A0b = c37026q;
        } else {
            this.A0b = new C37026Q(this.A0c);
        }
        this.A05 = new View(context);
        this.A0e = new C4454JE(this.A0c, this);
    }

    public C5135UJ(C5135UJ c5135uj) {
        this((Context) c5135uj.A0c, (String) null, c5135uj.A0d, true);
        this.A0D = c5135uj.A0D;
        this.A0a = c5135uj.A0a;
        this.A0B = c5135uj.A0B;
        this.A0j = true;
        this.A05 = new View(this.A0c);
    }

    public C5135UJ(C5371YA c5371ya, C5525ah c5525ah, C38038G c38038g, InterfaceC4443J3 interfaceC4443J3) {
        this((Context) c5371ya, (String) null, interfaceC4443J3, true);
        this.A0a = c5525ah;
        this.A0D = c38038g;
        this.A0j = true;
        this.A05 = new View(c5371ya);
    }

    public C5135UJ(C5371YA c5371ya, C5525ah c5525ah, C38038G c38038g, InterfaceC4443J3 interfaceC4443J3, C5484a2 c5484a2) {
        this(c5371ya, c5525ah, c38038g, interfaceC4443J3);
        this.A0B = c5484a2;
    }

    private int A00() {
        C38038G c38038g = this.A0D;
        if (c38038g != null) {
            return c38038g.A04();
        }
        C4186Eo c4186Eo = this.A0A;
        if (c4186Eo == null || c4186Eo.A0G() == null) {
            return 1;
        }
        return this.A0A.A0G().A04();
    }

    private int A01() {
        C38038G c38038g = this.A0D;
        if (c38038g != null) {
            return c38038g.A07();
        }
        C5525ah c5525ah = this.A0a;
        if (c5525ah != null) {
            int A0C = c5525ah.A0C();
            String[] strArr = A0m;
            if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[7] = "EUscbuPuA5cZxxPx7y6ncGc";
            strArr2[5] = "07NrZ6juCFttxvE5hiFlF8c";
            return A0C;
        }
        C4186Eo c4186Eo = this.A0A;
        if (c4186Eo != null && c4186Eo.A0G() != null) {
            return this.A0A.A0G().A07();
        }
        return 0;
    }

    private int A02() {
        C38038G c38038g = this.A0D;
        if (c38038g != null) {
            return c38038g.A08();
        }
        C5525ah c5525ah = this.A0a;
        if (c5525ah != null) {
            int A0D = c5525ah.A0D();
            String[] strArr = A0m;
            if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[1] = "wlXrbCoONy6aNPfJSLZ4JGG9g8lWOQWJ";
            strArr2[3] = "zMDzXw8vWIk5v34E7N5RdIcOKoPIh5je";
            return A0D;
        }
        C4186Eo c4186Eo = this.A0A;
        String[] strArr3 = A0m;
        if (strArr3[4].length() != strArr3[6].length()) {
            String[] strArr4 = A0m;
            strArr4[7] = "IJhE7OuQr9AUmHg0gZAU0NE";
            strArr4[5] = "Tpbr9nnLmrgR8Cas3OKWnYo";
            if (c4186Eo == null) {
                return 1000;
            }
        } else {
            String[] strArr5 = A0m;
            strArr5[0] = "x7i9CQzVOJPdqJX1dHOWNRL80PPtBuUS";
            strArr5[2] = "xh5QtfSCbDAINUU48h4MV8p0ljd4aaCa";
            if (c4186Eo == null) {
                return 1000;
            }
        }
        if (c4186Eo.A0G() != null) {
            return this.A0A.A0G().A08();
        }
        return 1000;
    }

    private int A03() {
        C38038G c38038g = this.A0D;
        if (c38038g != null) {
            return c38038g.A09();
        }
        C4186Eo c4186Eo = this.A0A;
        if (c4186Eo == null || c4186Eo.A0G() == null) {
            return 0;
        }
        return this.A0A.A0G().A09();
    }

    public static Drawable A05(C5371YA c5371ya, Bitmap bitmap, boolean z, String str) {
        BitmapDrawable A00;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(c5371ya.getResources(), bitmap);
        if (z && (A00 = C4826PJ.A00(c5371ya, str)) != null) {
            Drawable iconViewDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, A00});
            return iconViewDrawable;
        }
        return bitmapDrawable;
    }

    public static NativeAdBase A0A(Context context, String str, String str2) throws C4456JH {
        EnumC4459JL A00 = C4464JQ.A00(str2);
        if (A00 != null) {
            EnumC4459JL enumC4459JL = EnumC4459JL.A04;
            String[] strArr = A0m;
            if (strArr[7].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[0] = "9sjWaS9CbZxjWOFrlYfgckD2h0ahWze6";
            strArr2[2] = "CgLfFBC4KJYZcdRIWMiGUMQeYT9XpqO1";
            if (A00 == enumC4459JL) {
                return new NativeBannerAd(context, str);
            }
            EnumC4459JL template = EnumC4459JL.A05;
            if (A00 == template) {
                return new NativeAd(context, str);
            }
            throw new C4456JH(AdErrorType.BID_PAYLOAD_ERROR, String.format(Locale.US, A0W(42, 34, 84), A00));
        }
        throw new C4456JH(AdErrorType.BID_PAYLOAD_ERROR, String.format(Locale.US, A0W(114, 50, 50), str2));
    }

    private final C5525ah A0C() {
        C5525ah c5525ah = this.A0a;
        if (c5525ah != null && c5525ah.A0T()) {
            return c5525ah;
        }
        return null;
    }

    private C337212 A0F() {
        return A0G(false);
    }

    private C337212 A0G(boolean z) {
        C5525ah c5525ah = this.A0a;
        if (c5525ah != null && c5525ah.A0T()) {
            if (z) {
                this.A0a.A0I();
            }
            C5525ah c5525ah2 = this.A0a;
            String[] strArr = A0m;
            if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[7] = "bGIdjP48JCmqHZjd8yMcvy0";
            strArr2[5] = "TixE3qv3ULKos9kbBUakVg1";
            return c5525ah2.A0E();
        }
        return new C337212();
    }

    public static C5138UM A0K() {
        return new C5138UM();
    }

    public static C5135UJ A0L(NativeAdBaseApi nativeAdBaseApi) {
        if (nativeAdBaseApi instanceof Proxy) {
            return (C5135UJ) ((C362459) Proxy.getInvocationHandler(nativeAdBaseApi)).A04();
        }
        return (C5135UJ) nativeAdBaseApi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    /* renamed from: A0M, reason: merged with bridge method [inline-methods] */
    public final C4444J4 getAdChoicesIcon() {
        return A0F().A0E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    /* renamed from: A0O, reason: merged with bridge method [inline-methods] */
    public final C4445J5 getAdStarRating() {
        return A0F().A0H();
    }

    private AdPlacementType A0R() {
        if (this.A0J == EnumC4459JL.A05) {
            return AdPlacementType.NATIVE;
        }
        return AdPlacementType.NATIVE_BANNER;
    }

    private void A0Z() {
        for (View v : this.A0i) {
            v.setOnClickListener(null);
            v.setOnTouchListener(null);
            v.setOnLongClickListener(null);
        }
        this.A0i.clear();
    }

    private void A0a() {
        if (!TextUtils.isEmpty(getAdChoicesLinkUrl())) {
            C4532KZ.A0L(new C4532KZ(), this.A0c, C4535Kc.A00(getAdChoicesLinkUrl()), A1B());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0b() {
        this.A0f.A05();
        this.A0e.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0c() {
        C4906Qb c4906Qb = this.A0Q;
        if (c4906Qb != null) {
            c4906Qb.A0V();
            this.A0c.A0E().AAA();
            this.A0Q = null;
        }
    }

    public static void A0e(Drawable drawable, ImageView imageView) {
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            imageView.setBackground(null);
        } else {
            imageView.setBackgroundDrawable(null);
        }
    }

    private void A0g(FrameLayout frameLayout, String str) {
        View view = this.A0N;
        if (view != null) {
            frameLayout.removeView(view);
        }
        C4827PK A01 = C4826PJ.A01(C36415Q.A02(this.A0c), str);
        this.A0N = A01;
        if (A01 != null) {
            frameLayout.addView(A01, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(this.A0N);
        }
    }

    private void A0h(C5525ah c5525ah, boolean z) {
        if (c5525ah == null) {
            return;
        }
        boolean equals = this.A0E.equals(EnumC4438Iy.A04);
        String A0W = A0W(596, 6, 89);
        if (equals) {
            C337212 A0E = c5525ah.A0E();
            String clientToken = c5525ah.A6N();
            if (!TextUtils.isEmpty(clientToken)) {
                this.A0b.A0d(new C4427In(clientToken, this.A0c.A09()));
            }
            if (A0E.A0G() != null) {
                C37006O c37006o = new C37006O(A0E.A0G().getUrl(), A0E.A0G().getHeight(), A0E.A0G().getWidth(), c5525ah.A0G(), A0W(596, 6, 89));
                c37006o.A00 = this.A0C;
                this.A0b.A0V();
                this.A0b.A0b(c37006o);
            }
            if (!this.A0J.equals(EnumC4459JL.A04)) {
                if (A0E.A0F() != null) {
                    this.A0b.A0b(new C37006O(A0E.A0F().getUrl(), A0E.A0F().getHeight(), A0E.A0F().getWidth(), c5525ah.A0G(), A0W(596, 6, 89)));
                }
                List<C5135UJ> A0H = c5525ah.A0H();
                String[] strArr = A0m;
                if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0m;
                strArr2[1] = "BiVeVWtUTguxpSjeMqAkCwQXeKWOVTz4";
                strArr2[3] = "8sdR9nWPZ664Gt9BvBocaDJi5It1hBkX";
                if (A0H != null) {
                    for (C5135UJ c5135uj : c5525ah.A0H()) {
                        if (c5135uj.getAdCoverImage() != null) {
                            this.A0b.A0b(new C37006O(c5135uj.getAdCoverImage().getUrl(), c5135uj.getAdCoverImage().getHeight(), c5135uj.getAdCoverImage().getWidth(), c5525ah.A0G(), A0W(596, 6, 89)));
                        }
                    }
                }
                String A0d = A0E.A0d();
                if (!TextUtils.isEmpty(A0d)) {
                    this.A0b.A0a(new C36986M(A0d, c5525ah.A0G(), A0W(596, 6, 89), A0E.A0A()));
                }
            }
            AbstractC5510aS A0D = A0E.A0D();
            if (A0D != null && A0D.A0k()) {
                C36986M c36986m = new C36986M(A0D.A0L(), A0D.A0R(), A0W);
                c36986m.A04 = true;
                c36986m.A03 = A0W(0, 5, 0);
                this.A0b.A0X(c36986m);
            }
        }
        this.A0b.A0W(new C5142UQ(this, c5525ah, z), new C36956J(c5525ah.A0G(), A0W));
    }

    private void A0i(InterfaceC337313 interfaceC337313) {
        C5525ah c5525ah = this.A0a;
        if (c5525ah == null) {
            return;
        }
        c5525ah.A0K(interfaceC337313);
    }

    public static void A0j(NativeAdImageApi nativeAdImageApi, ImageView imageView, C5371YA c5371ya) {
        if (nativeAdImageApi != null && imageView != null) {
            new AsyncTaskC5063T8(imageView, c5371ya).A05(nativeAdImageApi.getHeight(), nativeAdImageApi.getWidth()).A07(nativeAdImageApi.getUrl());
        }
    }

    private final void A0m(InterfaceC5134UI interfaceC5134UI) {
        this.A0G = interfaceC5134UI;
    }

    private final void A0n(String str) {
        this.A0S = str;
    }

    private void A0o(List<View> list, View view) {
        InterfaceC4443J3 interfaceC4443J3 = this.A0d;
        if (interfaceC4443J3 != null && interfaceC4443J3.AFZ(view)) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                String[] strArr = A0m;
                String str = strArr[7];
                String str2 = strArr[5];
                int i3 = str.length();
                if (i3 != str2.length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0m;
                strArr2[1] = "SQxDsveS3BVeMl0nUnJayKxDlwKiSRwM";
                strArr2[3] = "CPUPH8uU8pe6dd8URnD7AGDEQ4lKFlLs";
                A0o(list, childAt);
            }
            return;
        }
        list.add(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0p() {
        return A18() == EnumC4449J9.A05 || A18() == EnumC4449J9.A03;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0q() {
        return A0F().A0h();
    }

    public final long A0x() {
        return this.A00;
    }

    public final C5525ah A0y() {
        return this.A0a;
    }

    public final AbstractC5510aS A0z() {
        return A0F().A0D();
    }

    public final C37026Q A10() {
        return this.A0b;
    }

    public final C5371YA A11() {
        return this.A0c;
    }

    public final ViewOnClickListenerC5137UL A12() {
        return this.A0F;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    /* renamed from: A13, reason: merged with bridge method [inline-methods] */
    public final C4444J4 getAdCoverImage() {
        return A0F().A0F();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    /* renamed from: A14, reason: merged with bridge method [inline-methods] */
    public final C4444J4 getAdIcon() {
        return A0F().A0G();
    }

    public final InterfaceC5134UI A15() {
        return this.A0G;
    }

    public final C4446J6 A16() {
        return this.A0H;
    }

    public final EnumC4447J7 A17() {
        return this.A0I;
    }

    public final EnumC4449J9 A18() {
        return A0F().A0I();
    }

    public final C4582LN A19() {
        return this.A0f;
    }

    public final C4906Qb A1A() {
        return this.A0R;
    }

    public final String A1B() {
        if (this.A0a == null || !isAdLoaded()) {
            return null;
        }
        return this.A0a.A6N();
    }

    public final String A1C() {
        return this.A0T;
    }

    public final String A1D() {
        return A0G(true).A0O();
    }

    public final String A1E() {
        return A0G(true).A0P();
    }

    public final String A1F() {
        return A0F().A0c();
    }

    public final String A1G() {
        C5525ah c5525ah = this.A0a;
        if (c5525ah == null || TextUtils.isEmpty(c5525ah.A0E().A0d())) {
            return null;
        }
        return this.A0b.A0S(this.A0a.A0E().A0d());
    }

    public final List<C5135UJ> A1H() {
        if (this.A0a == null || !isAdLoaded()) {
            return null;
        }
        return this.A0a.A0H();
    }

    public final void A1I() {
        if (!C34492H.A00(this.A0c.A01()).A0O(this.A0c, false)) {
            A0a();
            return;
        }
        C5371YA c5371ya = this.A0c;
        AbstractC4648MR A01 = C4649MS.A01(c5371ya, c5371ya.A09(), A1B(), this.A07);
        if (A01 == null) {
            A0a();
        } else {
            ((C5400Yd) this.A07.getNativeAdLayoutApi()).A03(A01);
            A01.A0K();
        }
    }

    public final void A1J(Drawable drawable) {
        this.A01 = drawable;
        A1c(drawable != null, true);
        String[] strArr = A0m;
        if (strArr[4].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0m;
        strArr2[4] = "Q96JEqttX0oIb74l";
        strArr2[6] = "mqYIcYUMJzEb";
    }

    public final void A1K(View view) {
        this.A0i.add(view);
        view.setOnClickListener(this.A0F);
        view.setOnTouchListener(this.A0F);
        if (Build.VERSION.SDK_INT >= 18) {
            boolean A12 = C4403IP.A12(view.getContext());
            String[] strArr = A0m;
            if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[4] = "GeTsVetQiODT9yUx";
            strArr2[6] = "UPeG8QvAHkrx";
            if (A12) {
                view.setOnLongClickListener(this.A0F);
            }
        }
    }

    public final void A1L(View view, ImageView imageView) {
        ArrayList arrayList = new ArrayList();
        A0o(arrayList, view);
        A0f(view, imageView, arrayList, true);
    }

    public final void A1M(View view, ImageView imageView, List<View> clickableViews) {
        A0f(view, imageView, clickableViews, true);
    }

    public final void A1N(View view, AdNativeComponentView adNativeComponentView) {
        ArrayList arrayList = new ArrayList();
        A0o(arrayList, view);
        A0f(view, adNativeComponentView, arrayList, false);
    }

    public final void A1O(View view, AdNativeComponentView adNativeComponentView, List<View> clickableViews) {
        A0f(view, adNativeComponentView, clickableViews, false);
    }

    public final void A1P(MediaView mediaView) {
        if (mediaView != null) {
            this.A0Y = true;
        }
    }

    public final void A1Q(MediaView mediaView) {
        if (mediaView != null) {
            this.A0Z = true;
        }
    }

    public final void A1R(NativeAdBase nativeAdBase, NativeAdListener nativeAdListener) {
        if (nativeAdListener == null) {
            return;
        }
        A0m(new C3956Al(nativeAdListener, nativeAdBase));
    }

    public final void A1S(NativeAdLayout nativeAdLayout) {
        this.A07 = nativeAdLayout;
    }

    public final void A1T(C5525ah c5525ah) {
        A0h(c5525ah, true);
        if (this.A0G != null) {
            List<C5135UJ> A0H = c5525ah.A0H();
            String[] strArr = A0m;
            if (strArr[7].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[0] = "OfB2JsewzcYgCxMvn97l0AOaUV28WOmd";
            strArr2[2] = "fN7XzjPm8qHCAEGwTiZWrbsVWAwnjwvJ";
            if (A0H != null) {
                C5144US c5144us = new C5144US(this);
                Iterator<C5135UJ> it = c5525ah.A0H().iterator();
                while (it.hasNext()) {
                    it.next().A0i(c5144us);
                }
            }
        }
    }

    public final void A1U(C5417Yu c5417Yu) {
        this.A0U = new WeakReference<>(c5417Yu);
    }

    public final void A1V(EnumC4438Iy enumC4438Iy, String str, C37086W c37086w) {
        if (str == null) {
            this.A0c.A0E().A2l();
        } else {
            this.A0c.A0E().A2k();
        }
        this.A00 = System.currentTimeMillis();
        if (this.A0j) {
            AdSettings.IntegrationErrorMode A00 = C34261u.A00(this.A0c);
            String A0W = A0W(566, 30, 115);
            AdSettings.IntegrationErrorMode integrationErrorMode = AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CRASH_DEBUG_MODE;
            if (!integrationErrorMode.equals(A00)) {
                C4455JG c4455jg = new C4455JG(AdErrorType.LOAD_AD_CALLED_MORE_THAN_ONCE, A0W(566, 30, 115));
                A11().A0E().A2i(C4581LM.A01(this.A00), c4455jg.A03().getErrorCode(), c4455jg.A04());
                InterfaceC5134UI interfaceC5134UI = this.A0G;
                if (interfaceC5134UI != null) {
                    interfaceC5134UI.ABH(c4455jg);
                } else {
                    Log.e(A0W(76, 17, 41), A0W);
                }
                C37857y c37857y = new C37857y(A0W);
                A11().A07().A9M(A0W(550, 3, 3), C37847x.A0c, c37857y);
            } else {
                throw new C34311z(A0W);
            }
        }
        this.A0j = true;
        this.A0E = enumC4438Iy;
        if (enumC4438Iy.equals(EnumC4438Iy.A05)) {
            this.A08 = EnumC337010.A05;
        }
        this.A0C = c37086w;
        C34231r c34231r = new C34231r(this.A0g, this.A0J, A0R(), null, 1);
        c34231r.A05(enumC4438Iy);
        c34231r.A06(this.A0S);
        c34231r.A07(this.A0T);
        C4186Eo c4186Eo = new C4186Eo(this.A0c, c34231r);
        this.A0A = c4186Eo;
        c4186Eo.A0O(new C5145UT(this));
        this.A0A.A0R(str);
    }

    public final void A1W(C4446J6 c4446j6) {
        this.A0H = c4446j6;
    }

    public final void A1X(EnumC4447J7 enumC4447J7) {
        this.A0I = enumC4447J7;
    }

    public final void A1Y(EnumC4459JL enumC4459JL) {
        if (!A0q()) {
            if (EnumC4459JL.A04.equals(enumC4459JL)) {
                C5371YA c5371ya = this.A0c;
                String[] strArr = A0m;
                if (strArr[7].length() != strArr[5].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0m;
                strArr2[7] = "er71GFUENUkH6mVEmd80tsw";
                strArr2[5] = "eRFgtOOg0hnVr16Te1PNaNs";
                c5371ya.A0E().A2o(AdPlacementType.NATIVE_BANNER.toString(), this.A0g);
            } else {
                this.A0c.A0E().A2o(AdPlacementType.NATIVE.toString(), this.A0g);
            }
        }
        this.A0J = enumC4459JL;
    }

    public final void A1Z(AbstractC4905Qa abstractC4905Qa) {
        this.A0V = new WeakReference<>(abstractC4905Qa);
    }

    public final void A1a(boolean z) {
        this.A0W = z;
    }

    public final void A1b(boolean z) {
        this.A0X = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        if (r3 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        r2 = r3.A0G();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e7, code lost:
    
        r2 = A0W(0, 0, 21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e4, code lost:
    
        if (r3 != null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A1c(boolean r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5135UJ.A1c(boolean, boolean):void");
    }

    public final boolean A1d() {
        return this.A07 == null;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4452JC
    public final int A6W() {
        View view = this.A06;
        if (view instanceof AdNativeComponentView) {
            View videoView = ((AdNativeComponentView) view).getAdContentsView();
            if (videoView instanceof C4849Pg) {
                return ((C4849Pg) videoView).getCurrentPosition();
            }
            return -1;
        }
        return -1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final NativeAdBase.NativeAdLoadConfigBuilder buildLoadAdConfig(NativeAdBase nativeAdBase) {
        return new C4450JA(this, nativeAdBase);
    }

    @Override // com.facebook.ads.InterfaceC3292Ad
    public final void destroy() {
        C4468JU.A05(A0W(553, 7, 7), A0W(363, 19, 23), A0W(5, 8, 76));
        if (C4403IP.A1X(this.A0c)) {
            A11().A0A().AFz(this.A03);
        }
        if (!A0q()) {
            this.A0c.A0E().A2p();
        }
        C4186Eo c4186Eo = this.A0A;
        if (c4186Eo != null) {
            c4186Eo.A0T(true);
            this.A0A = null;
        }
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void downloadMedia() {
        if (this.A0E.equals(EnumC4438Iy.A05)) {
            this.A08 = EnumC337010.A04;
        }
        this.A0E = EnumC4438Iy.A04;
        A0h(this.A0a, false);
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdBodyText() {
        return A0G(true).A0J();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdCallToAction() {
        return A0G(true).A0X();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdChoicesImageUrl() {
        if (getAdChoicesIcon() == null) {
            return null;
        }
        C4444J4 adChoicesIcon = getAdChoicesIcon();
        String[] strArr = A0m;
        if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0m;
        strArr2[7] = "MRTmAh7YnfwjJHGdoro5GGF";
        strArr2[5] = "5NAjexdbITBZf7E7VHPXfXw";
        return adChoicesIcon.getUrl();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdChoicesLinkUrl() {
        return A0F().A0K();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdChoicesText() {
        return A0F().A0L();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdHeadline() {
        return A0G(true).A0M();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdLinkDescription() {
        return A0G(true).A0N();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdSocialContext() {
        return A0G(true).A0R();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdTranslation() {
        return A0G(true).A0U();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdUntrimmedBodyText() {
        return A0G(true).A0V();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getAdvertiserName() {
        return A0G(true).A0W();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final float getAspectRatio() {
        C5525ah c5525ah = this.A0a;
        if (c5525ah != null) {
            C337212 A0E = c5525ah.A0E();
            String[] strArr = A0m;
            if (strArr[7].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[1] = "Gk0JtmCCXYpL8dPDyrRdSPBqQO7pSw2M";
            strArr2[3] = "hZFl2ZrFl9W40ZKmdwMt57qcTxbjzHrP";
            C4444J4 nativeAdImage = A0E.A0F();
            if (nativeAdImage != null) {
                int width = nativeAdImage.getWidth();
                int height = nativeAdImage.getHeight();
                if (height > 0) {
                    return width / height;
                }
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getId() {
        if (!isAdLoaded()) {
            return null;
        }
        String str = this.A0h;
        String[] strArr = A0m;
        if (strArr[4].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0m;
        strArr2[7] = "iawtn5ImZtHDfKUJHK1ePg9";
        strArr2[5] = "61vZsTsWUXSHOR043CjOsZn";
        return str;
    }

    @Override // com.facebook.ads.InterfaceC3292Ad
    public final String getPlacementId() {
        return this.A0g;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final Drawable getPreloadedIconViewDrawable() {
        C4444J4 A0G;
        Bitmap A0M;
        C5525ah adapter = this.A0a;
        if (adapter != null && (A0G = A0F().A0G()) != null && (A0M = this.A0b.A0M(A0G.getUrl())) != null) {
            C5371YA A11 = A11();
            boolean A1d = A1d();
            String[] strArr = A0m;
            if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[4] = "5rXv1LFjMRKkpcU7";
            strArr2[6] = "SFgDKFOuseBk";
            return A05(A11, A0M, A1d, A1C());
        }
        return null;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getPromotedTranslation() {
        return A0G(true).A0Q();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final String getSponsoredTranslation() {
        return A0G(true).A0S();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final boolean hasCallToAction() {
        C5525ah c5525ah = this.A0a;
        return c5525ah != null && c5525ah.A0S();
    }

    @Override // com.facebook.ads.InterfaceC3292Ad
    public final boolean isAdInvalidated() {
        boolean z = true;
        C4186Eo c4186Eo = this.A0A;
        if (c4186Eo != null) {
            z = c4186Eo.A0U();
        } else {
            C5484a2 c5484a2 = this.A0B;
            String[] strArr = A0m;
            if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0m;
            strArr2[7] = "v5uFzvuQ32LyebguaenlI2Y";
            strArr2[5] = "nsJGpwd0QPZOfVeZMyNRGWR";
            if (c5484a2 != null) {
                z = c5484a2.A0A();
            }
        }
        this.A0c.A0E().A4o(z);
        return z;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final boolean isAdLoaded() {
        C5525ah c5525ah = this.A0a;
        return c5525ah != null && c5525ah.A0T();
    }

    @Override // com.facebook.ads.InterfaceC3292Ad
    public final void loadAd() {
        C4468JU.A05(A0W(560, 6, 14), A0W(382, 24, 98), A0W(21, 8, 126));
        A1V(EnumC4438Iy.A00(NativeAdBase.MediaCacheFlag.ALL), null, new C37086W(false, -1, -1));
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void loadAd(NativeAdBase.NativeLoadAdConfig nativeLoadAdConfig) {
        C4468JU.A05(A0W(560, 6, 14), A0W(382, 24, 98), A0W(13, 8, 89));
        ((C4450JA) nativeLoadAdConfig).A00();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void onCtaBroadcast() {
        View view = this.A05;
        if (view != null) {
            view.performClick();
        }
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable th) {
        View view = this.A04;
        if (view != null) {
            view.post(new C5146UU(this));
        }
        String str = A0W(Opcodes.IF_ICMPLE, 16, 64) + C4572LD.A03(this.A0c, th);
        A11().A0E().A2i(C4581LM.A01(this.A00), 2001, str);
        InterfaceC5134UI interfaceC5134UI = this.A0G;
        if (interfaceC5134UI != null) {
            interfaceC5134UI.ABH(new C4455JG(2001, str));
        }
    }

    @Override // com.facebook.ads.InterfaceC3292Ad
    public final void setExtraHints(ExtraHints extraHints) {
        if (extraHints == null) {
            return;
        }
        A0n(extraHints.getHints());
        this.A0T = extraHints.getMediationData();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.A02 = onTouchListener;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
    
        if (com.facebook.ads.redexgen.p284X.C4403IP.A1X(r4) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        A11().A0A().AFz(r7.A03);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
    
        r3 = com.facebook.ads.redexgen.p284X.C5135UJ.A0o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0087, code lost:
    
        if (r3.containsKey(r7.A04) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (r3.get(r7.A04).get() != r7) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0097, code lost:
    
        r5 = r7.A04;
        r6 = r5 instanceof android.view.ViewGroup;
        r4 = com.facebook.ads.redexgen.p284X.C5135UJ.A0m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ab, code lost:
    
        if (r4[4].length() == r4[6].length()) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ad, code lost:
    
        r4 = com.facebook.ads.redexgen.p284X.C5135UJ.A0m;
        r4[0] = "lVWmVGygxw0UbRbggHe19cSptvLLteak";
        r4[2] = "yD1YSLWVotW9RM3Ng5RpEu8J61bKeSm7";
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b9, code lost:
    
        if (r6 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
    
        r0 = r7.A0K;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bd, code lost:
    
        if (r0 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00bf, code lost:
    
        ((android.view.ViewGroup) r5).removeView(r0);
        r7.A0K = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c6, code lost:
    
        r0 = r7.A0a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
    
        if (r0 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ca, code lost:
    
        r0.A0J();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d1, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 18) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d5, code lost:
    
        if (r7.A0L == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00dd, code lost:
    
        if (com.facebook.ads.redexgen.p284X.C4403IP.A12(r7.A0c) == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00df, code lost:
    
        r7.A0L.A07();
        r7.A04.getOverlay().remove(r7.A0L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ef, code lost:
    
        r3.remove(r7.A04);
        A0Z();
        r7.A04 = null;
        r7.A06 = null;
        r0 = r7.A0R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00fd, code lost:
    
        if (r0 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ff, code lost:
    
        r0.A0V();
        r7.A0R = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0104, code lost:
    
        A0c();
        r7.A09 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0109, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010a, code lost:
    
        if (r6 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0124, code lost:
    
        throw new java.lang.IllegalStateException(A0W(481, 38, 72));
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0111, code lost:
    
        if (com.facebook.ads.redexgen.p284X.C4403IP.A1X(r4) != false) goto L22;
     */
    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void unregisterView() {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5135UJ.unregisterView():void");
    }
}
