package sg.bigo.ads.p447ad.interstitial;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sg.bigo.ads.C8922R;
import sg.bigo.ads.api.NativeAdView;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.api.p454a.InterfaceC9000j;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p467h.C9072d;
import sg.bigo.ads.common.p467h.InterfaceC9073e;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9116a;
import sg.bigo.ads.common.utils.C9117b;
import sg.bigo.ads.common.utils.C9120e;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.common.view.AutoNextLineLinearLayout;
import sg.bigo.ads.common.view.RoundedFrameLayout;
import sg.bigo.ads.core.adview.InterfaceC9241g;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.p447ad.p448a.C8936c;

/* renamed from: sg.bigo.ads.ad.interstitial.j */
/* loaded from: classes4.dex */
public final class C8972j {

    /* renamed from: A */
    private Runnable f25709A;

    /* renamed from: B */
    private AlertDialog f25710B;

    /* renamed from: C */
    private View f25711C;

    /* renamed from: H */
    private int f25716H;

    /* renamed from: I */
    private long f25717I;

    /* renamed from: J */
    private boolean f25718J;

    /* renamed from: K */
    private Runnable f25719K;

    /* renamed from: a */
    final Context f25721a;

    /* renamed from: b */
    final C8936c f25722b;

    /* renamed from: c */
    final InterfaceC9007c f25723c;

    /* renamed from: d */
    final InterfaceC9000j f25724d;

    /* renamed from: e */
    FrameLayout f25725e;

    /* renamed from: f */
    FrameLayout f25726f;

    /* renamed from: l */
    boolean f25732l;

    /* renamed from: m */
    int f25733m;

    /* renamed from: o */
    long f25735o;

    /* renamed from: p */
    List<Integer> f25736p;

    /* renamed from: q */
    long f25737q;

    /* renamed from: r */
    Runnable f25738r;

    /* renamed from: s */
    Runnable f25739s;

    /* renamed from: t */
    Runnable f25740t;

    /* renamed from: v */
    final a f25742v;

    /* renamed from: w */
    final c f25743w;

    /* renamed from: x */
    final d f25744x;

    /* renamed from: y */
    private Runnable f25745y;

    /* renamed from: z */
    private Runnable f25746z;

    /* renamed from: g */
    boolean f25727g = true;

    /* renamed from: D */
    private boolean f25712D = false;

    /* renamed from: h */
    boolean f25728h = false;

    /* renamed from: E */
    private boolean f25713E = false;

    /* renamed from: i */
    boolean f25729i = false;

    /* renamed from: j */
    boolean f25730j = false;

    /* renamed from: k */
    boolean f25731k = false;

    /* renamed from: F */
    private boolean f25714F = false;

    /* renamed from: n */
    int f25734n = 0;

    /* renamed from: G */
    private long f25715G = -1;

    /* renamed from: L */
    private final List<Runnable> f25720L = new ArrayList();

    /* renamed from: u */
    public final b f25741u = new b();

    /* renamed from: sg.bigo.ads.ad.interstitial.j$a */
    static class a {

        /* renamed from: a */
        int f25820a;

        /* renamed from: b */
        boolean f25821b;

        /* renamed from: c */
        boolean f25822c;

        /* renamed from: d */
        boolean f25823d;

        /* renamed from: e */
        boolean f25824e;

        /* renamed from: f */
        int f25825f;

        /* renamed from: g */
        boolean f25826g;

        /* renamed from: h */
        int f25827h;

        /* renamed from: i */
        boolean f25828i;

        /* renamed from: j */
        int f25829j;

        /* renamed from: k */
        float f25830k;

        /* renamed from: l */
        float f25831l;

        /* renamed from: m */
        View f25832m;

        /* renamed from: n */
        View f25833n;

        /* renamed from: o */
        View f25834o;

        /* renamed from: p */
        C8972j f25835p;

        /* renamed from: q */
        final Map<View, InterfaceC9241g> f25836q;

        /* renamed from: r */
        final InterfaceC9241g f25837r;

        private a() {
            this.f25820a = 0;
            this.f25836q = new HashMap();
            this.f25837r = new InterfaceC9241g() { // from class: sg.bigo.ads.ad.interstitial.j.a.1
                @Override // sg.bigo.ads.core.adview.InterfaceC9241g
                /* renamed from: a */
                public final void mo29507a(int i2, int i3, int i4, int i5) {
                    C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Disable click by style config.");
                }
            };
        }

        /* synthetic */ a(byte b2) {
            this();
        }

        /* renamed from: a */
        static /* synthetic */ View m29867a(a aVar, View view, float f2, float f3) {
            ArrayList arrayList = new ArrayList();
            aVar.m29868a(view, f2, f3, 0, new int[2], arrayList);
            if (arrayList.size() > 0) {
                return arrayList.get(arrayList.size() - 1);
            }
            return null;
        }

        /* renamed from: a */
        private void m29868a(View view, float f2, float f3, int i2, int[] iArr, List<View> list) {
            if (i2 > 10) {
                return;
            }
            int i3 = i2 + 1;
            if (view == null) {
                return;
            }
            view.getLocationOnScreen(iArr);
            int i4 = iArr[0];
            int i5 = iArr[1];
            if (f2 > i4 && f2 < i4 + view.getWidth() && f3 > i5 && f3 < i5 + view.getHeight() && (view.getTag() instanceof Integer) && this.f25836q.containsKey(view)) {
                list.add(view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    m29868a(viewGroup.getChildAt(i6), f2, f3, i3, iArr, list);
                }
            }
        }

        /* renamed from: a */
        private void m29869a(final C8936c c8936c, final View view, final int i2) {
            final int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            view.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.ad.interstitial.j.a.2

                /* renamed from: a */
                boolean f25839a;

                /* renamed from: b */
                int f25840b;

                /* renamed from: c */
                int f25841c;

                /* renamed from: h */
                final /* synthetic */ int f25846h = 11;

                /* renamed from: a */
                private View m29873a(float f2) {
                    if (f2 < a.this.f25827h) {
                        return a.this.f25833n;
                    }
                    if (f2 > a.this.f25829j - a.this.f25825f) {
                        return a.this.f25834o;
                    }
                    return null;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    InterfaceC9241g interfaceC9241g;
                    int i3;
                    if (motionEvent.getActionMasked() == 0) {
                        a.this.f25830k = motionEvent.getRawX();
                        a.this.f25831l = motionEvent.getRawY();
                        this.f25840b = view.getScrollX();
                        this.f25841c = view.getScrollY();
                        this.f25839a = false;
                        a aVar = a.this;
                        aVar.f25832m = m29873a(aVar.f25831l);
                        if (a.this.f25832m == null) {
                            a aVar2 = a.this;
                            aVar2.f25832m = a.m29867a(aVar2, view, motionEvent.getRawX(), motionEvent.getRawY());
                        }
                        return !view.isScrollContainer();
                    }
                    if (motionEvent.getActionMasked() == 2) {
                        if (i2 == 3 && (Math.abs(motionEvent.getRawX() - a.this.f25830k) >= scaledTouchSlop || Math.abs(motionEvent.getRawY() - a.this.f25831l) >= scaledTouchSlop)) {
                            this.f25839a = true;
                        }
                    } else if (motionEvent.getActionMasked() == 1) {
                        float rawX = motionEvent.getRawX();
                        float rawY = motionEvent.getRawY();
                        View m29873a = m29873a(rawY);
                        if (m29873a == null) {
                            m29873a = a.m29867a(a.this, view, motionEvent.getRawX(), motionEvent.getRawY());
                        }
                        int i4 = i2;
                        if (i4 != 2 ? !(i4 != 3 ? m29873a == null : a.this.f25832m != m29873a || this.f25839a || Math.abs(rawX - a.this.f25830k) >= ((float) scaledTouchSlop) || Math.abs(rawY - a.this.f25831l) >= ((float) scaledTouchSlop)) : a.this.f25832m == m29873a) {
                            if (m29873a == a.this.f25833n) {
                                m29873a = view;
                                a aVar3 = a.this;
                                interfaceC9241g = aVar3.m29871a(c8936c, aVar3.f25828i ? c8936c : a.this.f25837r);
                                if (!a.this.f25828i) {
                                    C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Forbid click by up area.");
                                }
                                i3 = 24;
                            } else if (m29873a == a.this.f25834o) {
                                m29873a = view;
                                a aVar4 = a.this;
                                interfaceC9241g = aVar4.m29871a(c8936c, aVar4.f25826g ? c8936c : a.this.f25837r);
                                if (!a.this.f25826g) {
                                    C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Forbid click by below area.");
                                }
                                i3 = 25;
                            } else {
                                if (m29873a != null) {
                                    interfaceC9241g = a.this.f25836q.get(m29873a);
                                    Object tag = m29873a.getTag();
                                    if (tag instanceof Integer) {
                                        i3 = ((Integer) tag).intValue();
                                    }
                                } else {
                                    interfaceC9241g = null;
                                }
                                i3 = 0;
                            }
                            if (m29873a != null) {
                                if (interfaceC9241g == null) {
                                    interfaceC9241g = a.this.f25837r;
                                }
                                View view3 = view;
                                int x = (int) motionEvent.getX();
                                int y = (int) motionEvent.getY();
                                int i5 = this.f25846h;
                                int i6 = 0;
                                while (i6 < 100 && (view2.getParent() instanceof ViewGroup)) {
                                    i6++;
                                    if (view2 == view3 || (view2 instanceof NativeAdView)) {
                                        break;
                                    }
                                    x += view2.getLeft();
                                    y += view2.getTop();
                                    view2 = (View) view2.getParent();
                                }
                                if (interfaceC9241g != null) {
                                    interfaceC9241g.mo29507a(x, y, i5, i3);
                                }
                            }
                        }
                        if (Math.abs(rawX - a.this.f25830k) < scaledTouchSlop && Math.abs(rawY - a.this.f25831l) < scaledTouchSlop) {
                            return true;
                        }
                    }
                    return false;
                }
            });
        }

        /* renamed from: a */
        private void m29870a(C8936c c8936c, View view, View view2, InterfaceC9241g interfaceC9241g, int i2) {
            if (interfaceC9241g == null) {
                view2.setOnTouchListener(null);
            } else {
                m29869a(c8936c, view, i2);
            }
        }

        /* renamed from: a */
        final InterfaceC9241g m29871a(final C8936c c8936c, InterfaceC9241g interfaceC9241g) {
            return interfaceC9241g == c8936c ? new InterfaceC9241g() { // from class: sg.bigo.ads.ad.interstitial.j.a.3
                @Override // sg.bigo.ads.core.adview.InterfaceC9241g
                /* renamed from: a */
                public final void mo29507a(int i2, int i3, int i4, int i5) {
                    a.this.f25835p.f25731k = true;
                    c8936c.mo29507a(i2, i3, i4, i5);
                }
            } : interfaceC9241g;
        }

        /* renamed from: a */
        final void m29872a(C8936c c8936c, View view, View view2, int i2, InterfaceC9241g interfaceC9241g) {
            if (view.getTag() != null) {
                C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Error that touch view exists another tag.");
            }
            view.setTag(C8922R.id.content, "TouchView");
            view2.setTag(Integer.valueOf(i2));
            if (interfaceC9241g != null) {
                this.f25836q.put(view2, interfaceC9241g);
            }
            m29870a(c8936c, view, view2, interfaceC9241g, this.f25820a);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.j$b */
    public class b {

        /* renamed from: a */
        boolean f25850a = false;

        public b() {
        }

        /* renamed from: b */
        private void m29874b(Runnable runnable) {
            C8972j.m29850b(C8972j.this);
            C9060c.m30439a(2, runnable);
        }

        /* renamed from: a */
        public final boolean m29875a() {
            if (C8972j.this.f25727g && !this.f25850a) {
                this.f25850a = true;
                Runnable runnable = C8972j.this.f25739s;
                if (runnable != null) {
                    C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Show mid page due to close button pressed in main page.");
                    m29874b(runnable);
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        final boolean m29876a(Runnable runnable) {
            if (C8972j.this.f25727g && !this.f25850a) {
                this.f25850a = true;
                Runnable runnable2 = C8972j.this.f25739s;
                if (runnable2 == null && C8972j.this.f25738r != null) {
                    C9060c.m30441a(C8972j.this.f25738r);
                    runnable2 = C8972j.this.f25738r;
                    C8972j.this.f25739s = runnable2;
                }
                if (runnable2 != null) {
                    C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Show mid page due to video completion.");
                    C8972j.this.f25740t = runnable;
                    m29874b(runnable2);
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.j$c */
    static class c {

        /* renamed from: a */
        int f25852a;

        /* renamed from: b */
        int f25853b;

        /* renamed from: c */
        int f25854c;

        private c() {
        }

        /* synthetic */ c(byte b2) {
            this();
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.j$d */
    static class d {

        /* renamed from: a */
        long f25855a;

        /* renamed from: b */
        boolean f25856b;

        /* renamed from: c */
        private boolean f25857c;

        /* renamed from: d */
        private final Map<Integer, Long> f25858d;

        private d() {
            this.f25858d = new HashMap();
        }

        /* synthetic */ d(byte b2) {
            this();
        }

        /* renamed from: a */
        public static int m29877a(int i2, boolean z) {
            if (i2 == 1) {
                return z ? 2 : 1;
            }
            if (i2 == 2) {
                return 4;
            }
            if (i2 == 3) {
                return 3;
            }
            if (i2 == 4) {
                return 5;
            }
            return i2 == 5 ? 6 : 0;
        }

        /* renamed from: a */
        private static int m29878a(String str, int i2) {
            return (str + i2).hashCode();
        }

        /* renamed from: a */
        public final void m29879a(InterfaceC9007c interfaceC9007c, int i2, String str, int i3) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int m29878a = m29878a(str, i3);
            if (this.f25858d.get(Integer.valueOf(m29878a)) == null) {
                this.f25858d.put(Integer.valueOf(m29878a), Long.valueOf(SystemClock.elapsedRealtime()));
                C9252a.m31134a(interfaceC9007c, m29877a(i2, false), 1, String.valueOf(m29878a), 0L, false, 0, (String) null);
            }
        }

        /* renamed from: a */
        public final void m29880a(InterfaceC9007c interfaceC9007c, int i2, String str, int i3, int i4, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int m29878a = m29878a(str, i3);
            Long l2 = this.f25858d.get(Integer.valueOf(m29878a));
            if (l2 == null) {
                return;
            }
            C9252a.m31134a(interfaceC9007c, m29877a(i2, false), 6, String.valueOf(m29878a), SystemClock.elapsedRealtime() - l2.longValue(), true, i4, str2);
        }

        /* renamed from: a */
        public final void m29881a(InterfaceC9007c interfaceC9007c, boolean z, int i2, String str) {
            if (this.f25857c || this.f25855a <= 0) {
                return;
            }
            this.f25857c = true;
            C9252a.m31134a(interfaceC9007c, m29877a(1, z), 4, (String) null, SystemClock.elapsedRealtime() - this.f25855a, true, i2, str);
        }

        /* renamed from: b */
        public final void m29882b(InterfaceC9007c interfaceC9007c, int i2, String str, int i3) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int m29878a = m29878a(str, i3);
            Long l2 = this.f25858d.get(Integer.valueOf(m29878a));
            if (l2 == null) {
                return;
            }
            C9252a.m31134a(interfaceC9007c, m29877a(i2, false), 5, String.valueOf(m29878a), SystemClock.elapsedRealtime() - l2.longValue(), false, 0, (String) null);
        }
    }

    public C8972j(Context context, C8936c c8936c, InterfaceC9007c interfaceC9007c, InterfaceC9000j interfaceC9000j, Runnable runnable, Runnable runnable2, Runnable runnable3) {
        byte b2 = 0;
        this.f25742v = new a(b2);
        this.f25743w = new c(b2);
        this.f25744x = new d(b2);
        this.f25721a = context;
        this.f25722b = c8936c;
        this.f25723c = interfaceC9007c;
        this.f25724d = interfaceC9000j;
        this.f25745y = runnable;
        this.f25746z = runnable2;
        this.f25709A = runnable3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03ff  */
    /* JADX WARN: Type inference failed for: r0v56, types: [sg.bigo.ads.core.adview.g] */
    /* JADX WARN: Type inference failed for: r0v61, types: [sg.bigo.ads.core.adview.g] */
    /* JADX WARN: Type inference failed for: r0v66, types: [sg.bigo.ads.core.adview.g] */
    /* JADX WARN: Type inference failed for: r0v77, types: [sg.bigo.ads.core.adview.g] */
    /* JADX WARN: Type inference failed for: r47v0, types: [sg.bigo.ads.ad.interstitial.j] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.view.View m29837a(android.content.Context r48, sg.bigo.ads.p447ad.p448a.C8936c r49, final sg.bigo.ads.api.core.InterfaceC9007c r50, boolean r51) {
        /*
            Method dump skipped, instructions count: 1215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.p447ad.interstitial.C8972j.m29837a(android.content.Context, sg.bigo.ads.ad.a.c, sg.bigo.ads.api.core.c, boolean):android.view.View");
    }

    /* renamed from: a */
    private FrameLayout m29838a(Context context, View view, boolean z) {
        int i2;
        FrameLayout frameLayout = new FrameLayout(context);
        int i3 = this.f25743w.f25853b;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, z ? -1 : -2);
        if (i3 == 1) {
            int m30723a = C9120e.m30723a(context, 10);
            layoutParams.topMargin = m30723a;
            layoutParams.bottomMargin = m30723a;
            layoutParams.leftMargin = m30723a;
            layoutParams.rightMargin = m30723a;
            i2 = 17;
        } else {
            layoutParams.topMargin = C9120e.m30723a(context, 40);
            i2 = 80;
        }
        layoutParams.gravity = i2;
        frameLayout.addView(view, layoutParams);
        return frameLayout;
    }

    /* renamed from: a */
    private static LinearLayout m29839a(Context context, View view, int i2) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(C9132q.m30791b("#F0F3F4", -7829368));
        ImageView imageView = new ImageView(context);
        imageView.setId(C8922R.id.btn_close);
        imageView.setImageDrawable(C9116a.m30691a(context, C8922R.drawable.bigo_ad_ic_close_gray_light));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C9120e.m30723a(context, 24), C9120e.m30723a(context, 24), 21);
        layoutParams.rightMargin = C9120e.m30723a(context, 20);
        frameLayout.addView(imageView, layoutParams);
        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(-1, C9120e.m30723a(context, 48)));
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, i2));
        return linearLayout;
    }

    /* renamed from: a */
    private void m29840a(Context context, View view, C8936c c8936c, AutoNextLineLinearLayout autoNextLineLinearLayout, String[] strArr) {
        for (String str : strArr) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    TextView textView = new TextView(context);
                    textView.setText(str);
                    textView.setTextColor(C9132q.m30791b("#5F6367", -7829368));
                    textView.setTextSize(13.0f);
                    textView.setPadding(C9120e.m30723a(context, 12), C9120e.m30723a(context, 5), C9120e.m30723a(context, 12), C9120e.m30723a(context, 5));
                    textView.setGravity(17);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(-1);
                    gradientDrawable.setStroke(C9120e.m30723a(context, 1), C9132q.m30791b("#DBDDE0", -7829368));
                    gradientDrawable.setCornerRadius(C9120e.m30723a(context, 14));
                    textView.setBackground(gradientDrawable);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, C9120e.m30723a(context, 28));
                    layoutParams.topMargin = C9120e.m30723a(context, 12);
                    layoutParams.rightMargin = C9120e.m30723a(context, 12);
                    m29842a(view, textView, 27, c8936c, c8936c);
                    autoNextLineLinearLayout.addView(textView, layoutParams);
                }
            } catch (Exception unused) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [sg.bigo.ads.core.adview.g] */
    /* JADX WARN: Type inference failed for: r0v5, types: [sg.bigo.ads.core.adview.g] */
    /* JADX WARN: Type inference failed for: r18v0, types: [sg.bigo.ads.ad.interstitial.j] */
    /* renamed from: a */
    private void m29841a(Context context, ViewGroup viewGroup, C8936c c8936c, final InterfaceC9007c interfaceC9007c, String[] strArr) {
        String[] strArr2;
        LinearLayout linearLayout;
        String[] strArr3 = strArr;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        final ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < strArr3.length) {
            final String str = strArr3[i2];
            if (TextUtils.isEmpty(str) || !URLUtil.isNetworkUrl(str)) {
                strArr2 = strArr3;
                linearLayout = linearLayout2;
            } else {
                final int m30723a = C9120e.m30723a(context, 200);
                final RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(context);
                roundedFrameLayout.setCornerRadius(C9120e.m30723a(context, 4));
                roundedFrameLayout.setStrokeWidth(C9120e.m30723a(context, 1));
                roundedFrameLayout.setStrokeColor(C9132q.m30791b("#08000000", -7829368));
                final AdImageView adImageView = new AdImageView(context);
                adImageView.setBackgroundColor(C9132q.m30791b("#FFE1E1E6", -7829368));
                adImageView.setImageDrawable(C9116a.m30691a(context, C8922R.drawable.bigo_ad_icon_default_only_icon));
                this.f25744x.m29879a(interfaceC9007c, 2, str, i2);
                LinearLayout linearLayout3 = linearLayout2;
                final int i3 = i2;
                InterfaceC9073e interfaceC9073e = new InterfaceC9073e() { // from class: sg.bigo.ads.ad.interstitial.j.9
                    @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                    /* renamed from: a */
                    public final void mo29500a(int i4, String str2, String str3) {
                        C8972j.this.f25744x.m29880a(interfaceC9007c, 2, str, i3, i4, str2);
                    }

                    @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                    /* renamed from: a */
                    public final void mo29501a(Bitmap bitmap, C9072d c9072d) {
                        ViewGroup.LayoutParams layoutParams;
                        adImageView.setBackground(null);
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        if (width > 0 && height > 0 && (layoutParams = roundedFrameLayout.getLayoutParams()) != null) {
                            layoutParams.width = (width * m30723a) / height;
                        }
                        adImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        C8972j.this.f25744x.m29882b(interfaceC9007c, 2, str, i3);
                    }
                };
                adImageView.m30816a(interfaceC9073e);
                arrayList.add(interfaceC9073e);
                m29843a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.10
                    @Override // java.lang.Runnable
                    public final void run() {
                        adImageView.m30814a();
                    }
                });
                adImageView.m30815a(str, interfaceC9007c.mo30100aa());
                roundedFrameLayout.addView(adImageView, new FrameLayout.LayoutParams(-1, -1));
                m29842a(viewGroup, roundedFrameLayout, 5, c8936c, this.f25742v.f25822c ? c8936c : this.f25742v.f25837r);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C9120e.m30723a(context, 100), m30723a);
                layoutParams.leftMargin = i2 == 0 ? C9120e.m30723a(context, 20) : C9120e.m30723a(context, 12);
                strArr2 = strArr;
                if (i2 + 1 == strArr2.length) {
                    layoutParams.rightMargin = C9120e.m30723a(context, 20);
                }
                linearLayout = linearLayout3;
                linearLayout.addView(roundedFrameLayout, layoutParams);
            }
            m29843a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.11
                @Override // java.lang.Runnable
                public final void run() {
                    arrayList.clear();
                }
            });
            i2++;
            strArr3 = strArr2;
            linearLayout2 = linearLayout;
        }
        LinearLayout linearLayout4 = linearLayout2;
        m29842a(viewGroup, viewGroup, 18, c8936c, this.f25742v.f25823d ? c8936c : this.f25742v.f25837r);
        viewGroup.addView(linearLayout4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29842a(View view, View view2, int i2, C8936c c8936c, InterfaceC9241g interfaceC9241g) {
        a aVar = this.f25742v;
        aVar.m29872a(c8936c, view, view2, i2, aVar.m29871a(c8936c, interfaceC9241g));
    }

    /* renamed from: a */
    private void m29843a(Runnable runnable) {
        this.f25720L.add(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ void m29844a(sg.bigo.ads.p447ad.interstitial.C8972j r18, final android.content.Context r19, final sg.bigo.ads.p447ad.p448a.C8936c r20, final sg.bigo.ads.api.core.InterfaceC9007c r21) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.p447ad.interstitial.C8972j.m29844a(sg.bigo.ads.ad.interstitial.j, android.content.Context, sg.bigo.ads.ad.a.c, sg.bigo.ads.api.core.c):void");
    }

    /* renamed from: a */
    static /* synthetic */ void m29845a(C8972j c8972j, final Context context, final C8936c c8936c, final InterfaceC9007c interfaceC9007c, int i2) {
        C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Notify mid page content view render failed, try next render way.");
        c8972j.f25734n = i2;
        C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.16
            @Override // java.lang.Runnable
            public final void run() {
                C8972j.m29844a(C8972j.this, context, c8936c, interfaceC9007c);
            }
        });
    }

    /* renamed from: a */
    private void m29847a(InterfaceC9007c interfaceC9007c) {
        C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "All render way failed.");
        this.f25728h = true;
        C9252a.m31145a(interfaceC9007c, "0", d.m29877a(this.f25733m, this.f25732l), this.f25734n);
        m29862d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [sg.bigo.ads.core.adview.g] */
    /* JADX WARN: Type inference failed for: r0v15, types: [sg.bigo.ads.core.adview.g] */
    /* renamed from: a */
    static /* synthetic */ boolean m29848a(C8972j c8972j) {
        String str;
        final Context context = c8972j.f25721a;
        final C8936c c8936c = c8972j.f25722b;
        final InterfaceC9007c interfaceC9007c = c8972j.f25723c;
        if (c8972j.m29858a(context, c8936c, interfaceC9007c, c8972j.f25724d)) {
            final int i2 = c8972j.f25733m;
            final boolean z = c8972j.f25732l;
            C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Try show mid page.");
            View view = c8972j.f25711C;
            boolean z2 = c8972j.f25712D;
            boolean z3 = c8972j.f25728h;
            if (z2 && view != null) {
                StringBuilder sb = new StringBuilder("Show mid page content, render way: ");
                sb.append(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? "UNKNOWN" : "LOADING" : "FALLBACK" : "IMAGE" : "NATIVE" : "WEB_VIEW");
                sb.append(".");
                C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", sb.toString());
                if (c8972j.m29853i()) {
                    boolean z4 = c8972j.f25733m == 3;
                    final FrameLayout m29838a = c8972j.m29838a(context, c8972j.m29849b(context, view, z4), z4);
                    c8972j.f25713E = true;
                    if (interfaceC9007c instanceof InterfaceC9018n) {
                        ((InterfaceC9018n) interfaceC9007c).mo30221e(d.m29877a(i2, z));
                    }
                    C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.19
                        @Override // java.lang.Runnable
                        public final void run() {
                            C8972j c8972j2 = C8972j.this;
                            Context context2 = context;
                            InterfaceC9007c interfaceC9007c2 = interfaceC9007c;
                            FrameLayout frameLayout = m29838a;
                            if (!c8972j2.f25730j) {
                                c8972j2.m29857a(context2, interfaceC9007c2, frameLayout);
                                c8972j2.f25725e = frameLayout;
                                return;
                            }
                            FrameLayout frameLayout2 = c8972j2.f25726f;
                            if (frameLayout2 != null) {
                                frameLayout2.removeAllViews();
                                c8972j2.m29859a(frameLayout);
                                frameLayout2.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                            }
                            c8972j2.f25725e = frameLayout2;
                            c8972j2.f25730j = false;
                            if ((interfaceC9007c2 instanceof InterfaceC9018n) && c8972j2.f25735o == 0) {
                                c8972j2.f25735o = SystemClock.elapsedRealtime();
                                ((InterfaceC9018n) interfaceC9007c2).mo30216b(c8972j2.f25735o);
                            }
                            C9252a.m31145a(interfaceC9007c2, "1", d.m29877a(c8972j2.f25733m, c8972j2.f25732l), c8972j2.f25734n);
                        }
                    });
                }
                return true;
            }
            if (z3) {
                str = "Failed to show mid page due to unavailable.";
            } else {
                if (!z2 && view != null) {
                    C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Show mid page loading.");
                    if (c8972j.m29853i()) {
                        final FrameLayout frameLayout = new FrameLayout(context);
                        View m30692a = C9116a.m30692a(context, C8922R.layout.bigo_ad_layout_interstitial_mid_page_loading_view, null, false);
                        if (m30692a != null) {
                            c8972j.f25730j = true;
                            FrameLayout m29838a2 = c8972j.m29838a(context, (View) c8972j.m29849b(context, m29839a(context, m30692a, -1), true), true);
                            frameLayout.addView(m29838a2, new FrameLayout.LayoutParams(-1, -1));
                            c8972j.m29842a(m30692a, m30692a, 18, c8936c, c8972j.f25742v.f25821b ? c8936c : c8972j.f25742v.f25837r);
                            c8972j.m29842a(m29838a2, m29838a2, 18, c8936c, c8972j.f25742v.f25821b ? c8936c : c8972j.f25742v.f25837r);
                            c8972j.f25726f = frameLayout;
                            if (interfaceC9007c instanceof InterfaceC9018n) {
                                ((InterfaceC9018n) interfaceC9007c).mo30221e(6);
                            }
                            c8972j.f25733m = 5;
                            C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.22
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C8972j.this.m29857a(context, interfaceC9007c, frameLayout);
                                }
                            });
                        }
                    }
                    return true;
                }
                str = "Failed to show mid page due to unknown reason.";
            }
            C9080a.m30532a(0, "InterstitialMidPageRenderer", str);
        }
        return false;
    }

    /* renamed from: b */
    private FrameLayout m29849b(Context context, View view, boolean z) {
        int i2 = this.f25743w.f25853b;
        RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(context);
        if (i2 == 1) {
            roundedFrameLayout.setCornerRadius(C9120e.m30723a(context, 12));
        } else {
            roundedFrameLayout.m30819a(C9120e.m30723a(context, 12), C9120e.m30723a(context, 12), C9120e.m30723a(context, 0), C9120e.m30723a(context, 0));
        }
        roundedFrameLayout.addView(view, new FrameLayout.LayoutParams(-1, z ? -1 : -2));
        return roundedFrameLayout;
    }

    /* renamed from: b */
    static /* synthetic */ void m29850b(C8972j c8972j) {
        c8972j.f25738r = null;
        c8972j.f25739s = null;
    }

    /* renamed from: b */
    private boolean m29851b(FrameLayout frameLayout) {
        int i2;
        final View findViewById = frameLayout.findViewById(C8922R.id.btn_close);
        if (findViewById == null) {
            return false;
        }
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.interstitial.j.20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C8972j.this.m29862d();
            }
        });
        InterfaceC9000j interfaceC9000j = this.f25724d;
        if (interfaceC9000j != null) {
            i2 = interfaceC9000j.mo30028a("mid_page.force_staying_time");
            if (i2 < 0 || i2 > 5) {
                i2 = 3;
            }
        } else {
            i2 = 0;
        }
        if (i2 == 0) {
            findViewById.setVisibility(0);
            return true;
        }
        findViewById.setVisibility(4);
        C9060c.m30440a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.21
            @Override // java.lang.Runnable
            public final void run() {
                findViewById.setVisibility(0);
            }
        }, i2 * 1000);
        return true;
    }

    /* renamed from: h */
    private void m29852h() {
        Runnable runnable;
        if (this.f25741u.f25850a) {
            if ((this.f25713E || this.f25730j) && this.f25714F && (runnable = this.f25709A) != null) {
                runnable.run();
                this.f25709A = null;
            }
        }
    }

    /* renamed from: i */
    private boolean m29853i() {
        return (!this.f25727g || this.f25713E || this.f25729i) ? false : true;
    }

    /* renamed from: a */
    final void m29854a() {
        if (this.f25719K != null || this.f25715G <= 0) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.12
            @Override // java.lang.Runnable
            public final void run() {
                C8972j c8972j = C8972j.this;
                c8972j.f25728h = true;
                c8972j.m29865g();
            }
        };
        this.f25719K = runnable;
        C9060c.m30440a(2, runnable, this.f25715G);
    }

    /* renamed from: a */
    final void m29855a(int i2, boolean z) {
        C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Notify mid page content view rendered.");
        this.f25712D = true;
        this.f25733m = i2;
        this.f25732l = z;
        if (this.f25730j) {
            C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Loading page is showing, turn to show mid page.");
            C9060c.m30439a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.15
                @Override // java.lang.Runnable
                public final void run() {
                    C8972j.m29848a(C8972j.this);
                }
            });
        }
    }

    /* renamed from: a */
    final void m29856a(long j2) {
        Runnable runnable = this.f25738r;
        this.f25717I = SystemClock.elapsedRealtime();
        C9060c.m30441a(runnable);
        C9060c.m30440a(2, runnable, j2);
    }

    /* renamed from: a */
    final void m29857a(Context context, InterfaceC9007c interfaceC9007c, final FrameLayout frameLayout) {
        boolean m29859a = m29859a(frameLayout);
        if ((interfaceC9007c instanceof InterfaceC9018n) && this.f25735o == 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f25735o = elapsedRealtime;
            ((InterfaceC9018n) interfaceC9007c).mo30216b(elapsedRealtime);
        }
        C9252a.m31145a(interfaceC9007c, "1", d.m29877a(this.f25733m, this.f25732l), this.f25734n);
        AlertDialog create = new AlertDialog.Builder(context).setCancelable(!m29859a).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: sg.bigo.ads.ad.interstitial.j.23
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C8972j.this.f25729i = true;
                C8972j.this.f25730j = false;
            }
        }).create();
        create.requestWindowFeature(1);
        create.show();
        Window window = create.getWindow();
        window.getDecorView().setPadding(0, 0, 0, 0);
        window.setGravity(17);
        window.setContentView(frameLayout);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        this.f25710B = create;
        frameLayout.setVisibility(4);
        frameLayout.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.2
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = C8972j.this.f25743w.f25853b;
                frameLayout.setVisibility(0);
                if (i2 == 1) {
                    C8964b.m29796d(frameLayout);
                } else {
                    C8964b.m29789a(frameLayout, 400L, new C9117b.a());
                }
            }
        });
        Runnable runnable = this.f25745y;
        if (runnable != null) {
            runnable.run();
            this.f25745y = null;
            this.f25714F = true;
        }
    }

    /* renamed from: a */
    final boolean m29858a(Context context, C8936c c8936c, InterfaceC9007c interfaceC9007c, InterfaceC9000j interfaceC9000j) {
        String str;
        if (context == null) {
            str = "Invalid context.";
        } else if (c8936c == null) {
            str = "Invalid native ad.";
        } else if (interfaceC9007c == null) {
            str = "Invalid adData.";
        } else if (interfaceC9000j == null) {
            str = "Invalid style config.";
        } else {
            if (!this.f25713E) {
                return true;
            }
            str = "Mid page has been shown.";
        }
        C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", str);
        return false;
    }

    /* renamed from: a */
    final boolean m29859a(FrameLayout frameLayout) {
        final View findViewById = frameLayout.findViewById(C8922R.id.btn_cta);
        if (findViewById != null && this.f25742v.f25824e) {
            C8964b.m29797e(findViewById);
            m29843a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.3
                @Override // java.lang.Runnable
                public final void run() {
                    findViewById.clearAnimation();
                }
            });
        }
        return m29851b(frameLayout);
    }

    /* renamed from: b */
    public final void m29860b() {
        C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Mid page resume.");
        if (this.f25731k) {
            C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Dismiss page after click.");
            C9060c.m30439a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.17
                @Override // java.lang.Runnable
                public final void run() {
                    C8972j.this.m29863e();
                }
            });
        } else {
            if (!this.f25718J || this.f25737q <= 0 || this.f25738r == null) {
                return;
            }
            this.f25718J = false;
            C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Resume show task for " + this.f25737q + " ms.");
            m29856a(this.f25737q);
        }
    }

    /* renamed from: c */
    public final void m29861c() {
        Runnable runnable = this.f25738r;
        if (this.f25718J || this.f25737q <= 0 || runnable == null) {
            return;
        }
        this.f25718J = true;
        C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Pause show task.");
        C9060c.m30441a(runnable);
        this.f25737q -= SystemClock.elapsedRealtime() - this.f25717I;
    }

    /* renamed from: d */
    final void m29862d() {
        int i2 = this.f25743w.f25853b;
        final FrameLayout frameLayout = this.f25730j ? this.f25726f : this.f25725e;
        if (frameLayout == null) {
            m29863e();
            return;
        }
        C9117b.a aVar = new C9117b.a() { // from class: sg.bigo.ads.ad.interstitial.j.18
            @Override // sg.bigo.ads.common.utils.C9117b.a, android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                frameLayout.clearAnimation();
                frameLayout.setVisibility(8);
                C8972j.this.m29863e();
            }
        };
        if (i2 != 1) {
            C8964b.m29793b(frameLayout, aVar);
            return;
        }
        AnimationSet animationSet = new AnimationSet(true);
        Interpolator m30705a = C9117b.m30705a(2);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(200L);
        alphaAnimation.setInterpolator(m30705a);
        animationSet.addAnimation(alphaAnimation);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.1f, 1.0f, 0.1f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(300L);
        alphaAnimation.setInterpolator(m30705a);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setAnimationListener(aVar);
        frameLayout.startAnimation(animationSet);
    }

    /* renamed from: e */
    final void m29863e() {
        if (this.f25710B != null) {
            C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Dismiss mid page.");
            this.f25710B.dismiss();
            this.f25710B = null;
            m29864f();
            m29852h();
        }
        m29865g();
    }

    /* renamed from: f */
    final void m29864f() {
        Runnable runnable;
        if (!this.f25714F || (runnable = this.f25746z) == null) {
            return;
        }
        runnable.run();
        this.f25745y = null;
    }

    /* renamed from: g */
    final void m29865g() {
        C9080a.m30531a(0, 3, "InterstitialMidPageRenderer", "Mid page clean unused resource.");
        Iterator<Runnable> it = this.f25720L.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.f25720L.clear();
        Runnable runnable = this.f25738r;
        if (runnable != null) {
            C9060c.m30441a(runnable);
        }
        Runnable runnable2 = this.f25719K;
        if (runnable2 != null) {
            C9060c.m30441a(runnable2);
        }
        this.f25738r = null;
        this.f25739s = null;
        this.f25729i = true;
        this.f25725e = null;
    }
}
