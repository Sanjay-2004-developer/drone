package sg.bigo.ads.ad.interstitial;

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
import sg.bigo.ads.R;
import sg.bigo.ads.api.NativeAdView;
import sg.bigo.ads.common.utils.b;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.common.view.AutoNextLineLinearLayout;
import sg.bigo.ads.common.view.RoundedFrameLayout;

/* loaded from: classes4.dex */
public final class j {
    private Runnable A;
    private AlertDialog B;
    private View C;
    private int H;
    private long I;
    private boolean J;
    private Runnable K;

    /* renamed from: a, reason: collision with root package name */
    final Context f17979a;

    /* renamed from: b, reason: collision with root package name */
    final sg.bigo.ads.ad.a.c f17980b;

    /* renamed from: c, reason: collision with root package name */
    final sg.bigo.ads.api.core.c f17981c;

    /* renamed from: d, reason: collision with root package name */
    final sg.bigo.ads.api.a.j f17982d;

    /* renamed from: e, reason: collision with root package name */
    FrameLayout f17983e;

    /* renamed from: f, reason: collision with root package name */
    FrameLayout f17984f;

    /* renamed from: l, reason: collision with root package name */
    boolean f17990l;

    /* renamed from: m, reason: collision with root package name */
    int f17991m;

    /* renamed from: o, reason: collision with root package name */
    long f17993o;

    /* renamed from: p, reason: collision with root package name */
    List<Integer> f17994p;

    /* renamed from: q, reason: collision with root package name */
    long f17995q;

    /* renamed from: r, reason: collision with root package name */
    Runnable f17996r;

    /* renamed from: s, reason: collision with root package name */
    Runnable f17997s;
    Runnable t;
    final a v;
    final c w;
    final d x;
    private Runnable y;
    private Runnable z;

    /* renamed from: g, reason: collision with root package name */
    boolean f17985g = true;
    private boolean D = false;

    /* renamed from: h, reason: collision with root package name */
    boolean f17986h = false;
    private boolean E = false;

    /* renamed from: i, reason: collision with root package name */
    boolean f17987i = false;

    /* renamed from: j, reason: collision with root package name */
    boolean f17988j = false;

    /* renamed from: k, reason: collision with root package name */
    boolean f17989k = false;
    private boolean F = false;

    /* renamed from: n, reason: collision with root package name */
    int f17992n = 0;
    private long G = -1;
    private final List<Runnable> L = new ArrayList();
    public final b u = new b();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        int f18071a;

        /* renamed from: b, reason: collision with root package name */
        boolean f18072b;

        /* renamed from: c, reason: collision with root package name */
        boolean f18073c;

        /* renamed from: d, reason: collision with root package name */
        boolean f18074d;

        /* renamed from: e, reason: collision with root package name */
        boolean f18075e;

        /* renamed from: f, reason: collision with root package name */
        int f18076f;

        /* renamed from: g, reason: collision with root package name */
        boolean f18077g;

        /* renamed from: h, reason: collision with root package name */
        int f18078h;

        /* renamed from: i, reason: collision with root package name */
        boolean f18079i;

        /* renamed from: j, reason: collision with root package name */
        int f18080j;

        /* renamed from: k, reason: collision with root package name */
        float f18081k;

        /* renamed from: l, reason: collision with root package name */
        float f18082l;

        /* renamed from: m, reason: collision with root package name */
        View f18083m;

        /* renamed from: n, reason: collision with root package name */
        View f18084n;

        /* renamed from: o, reason: collision with root package name */
        View f18085o;

        /* renamed from: p, reason: collision with root package name */
        j f18086p;

        /* renamed from: q, reason: collision with root package name */
        final Map<View, sg.bigo.ads.core.adview.g> f18087q;

        /* renamed from: r, reason: collision with root package name */
        final sg.bigo.ads.core.adview.g f18088r;

        private a() {
            this.f18071a = 0;
            this.f18087q = new HashMap();
            this.f18088r = new sg.bigo.ads.core.adview.g() { // from class: sg.bigo.ads.ad.interstitial.j.a.1
                @Override // sg.bigo.ads.core.adview.g
                public final void a(int i2, int i3, int i4, int i5) {
                    sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Disable click by style config.");
                }
            };
        }

        /* synthetic */ a(byte b2) {
            this();
        }

        static /* synthetic */ View a(a aVar, View view, float f2, float f3) {
            ArrayList arrayList = new ArrayList();
            aVar.a(view, f2, f3, 0, new int[2], arrayList);
            if (arrayList.size() > 0) {
                return arrayList.get(arrayList.size() - 1);
            }
            return null;
        }

        private void a(View view, float f2, float f3, int i2, int[] iArr, List<View> list) {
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
            if (f2 > i4 && f2 < i4 + view.getWidth() && f3 > i5 && f3 < i5 + view.getHeight() && (view.getTag() instanceof Integer) && this.f18087q.containsKey(view)) {
                list.add(view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    a(viewGroup.getChildAt(i6), f2, f3, i3, iArr, list);
                }
            }
        }

        private void a(final sg.bigo.ads.ad.a.c cVar, final View view, final int i2) {
            final int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            view.setOnTouchListener(new View.OnTouchListener() { // from class: sg.bigo.ads.ad.interstitial.j.a.2

                /* renamed from: a, reason: collision with root package name */
                boolean f18090a;

                /* renamed from: b, reason: collision with root package name */
                int f18091b;

                /* renamed from: c, reason: collision with root package name */
                int f18092c;

                /* renamed from: h, reason: collision with root package name */
                final /* synthetic */ int f18097h = 11;

                private View a(float f2) {
                    if (f2 < a.this.f18078h) {
                        return a.this.f18084n;
                    }
                    if (f2 > a.this.f18080j - a.this.f18076f) {
                        return a.this.f18085o;
                    }
                    return null;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    sg.bigo.ads.core.adview.g gVar;
                    int i3;
                    if (motionEvent.getActionMasked() == 0) {
                        a.this.f18081k = motionEvent.getRawX();
                        a.this.f18082l = motionEvent.getRawY();
                        this.f18091b = view.getScrollX();
                        this.f18092c = view.getScrollY();
                        this.f18090a = false;
                        a aVar = a.this;
                        aVar.f18083m = a(aVar.f18082l);
                        if (a.this.f18083m == null) {
                            a aVar2 = a.this;
                            aVar2.f18083m = a.a(aVar2, view, motionEvent.getRawX(), motionEvent.getRawY());
                        }
                        return !view.isScrollContainer();
                    }
                    if (motionEvent.getActionMasked() == 2) {
                        if (i2 == 3 && (Math.abs(motionEvent.getRawX() - a.this.f18081k) >= scaledTouchSlop || Math.abs(motionEvent.getRawY() - a.this.f18082l) >= scaledTouchSlop)) {
                            this.f18090a = true;
                        }
                    } else if (motionEvent.getActionMasked() == 1) {
                        float rawX = motionEvent.getRawX();
                        float rawY = motionEvent.getRawY();
                        View a2 = a(rawY);
                        if (a2 == null) {
                            a2 = a.a(a.this, view, motionEvent.getRawX(), motionEvent.getRawY());
                        }
                        int i4 = i2;
                        if (i4 != 2 ? !(i4 != 3 ? a2 == null : a.this.f18083m != a2 || this.f18090a || Math.abs(rawX - a.this.f18081k) >= ((float) scaledTouchSlop) || Math.abs(rawY - a.this.f18082l) >= ((float) scaledTouchSlop)) : a.this.f18083m == a2) {
                            if (a2 == a.this.f18084n) {
                                a2 = view;
                                a aVar3 = a.this;
                                gVar = aVar3.a(cVar, aVar3.f18079i ? cVar : a.this.f18088r);
                                if (!a.this.f18079i) {
                                    sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Forbid click by up area.");
                                }
                                i3 = 24;
                            } else if (a2 == a.this.f18085o) {
                                a2 = view;
                                a aVar4 = a.this;
                                gVar = aVar4.a(cVar, aVar4.f18077g ? cVar : a.this.f18088r);
                                if (!a.this.f18077g) {
                                    sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Forbid click by below area.");
                                }
                                i3 = 25;
                            } else {
                                if (a2 != null) {
                                    gVar = a.this.f18087q.get(a2);
                                    Object tag = a2.getTag();
                                    if (tag instanceof Integer) {
                                        i3 = ((Integer) tag).intValue();
                                    }
                                } else {
                                    gVar = null;
                                }
                                i3 = 0;
                            }
                            if (a2 != null) {
                                if (gVar == null) {
                                    gVar = a.this.f18088r;
                                }
                                View view3 = view;
                                int x = (int) motionEvent.getX();
                                int y = (int) motionEvent.getY();
                                int i5 = this.f18097h;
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
                                if (gVar != null) {
                                    gVar.a(x, y, i5, i3);
                                }
                            }
                        }
                        if (Math.abs(rawX - a.this.f18081k) < scaledTouchSlop && Math.abs(rawY - a.this.f18082l) < scaledTouchSlop) {
                            return true;
                        }
                    }
                    return false;
                }
            });
        }

        private void a(sg.bigo.ads.ad.a.c cVar, View view, View view2, sg.bigo.ads.core.adview.g gVar, int i2) {
            if (gVar == null) {
                view2.setOnTouchListener(null);
            } else {
                a(cVar, view, i2);
            }
        }

        final sg.bigo.ads.core.adview.g a(final sg.bigo.ads.ad.a.c cVar, sg.bigo.ads.core.adview.g gVar) {
            return gVar == cVar ? new sg.bigo.ads.core.adview.g() { // from class: sg.bigo.ads.ad.interstitial.j.a.3
                @Override // sg.bigo.ads.core.adview.g
                public final void a(int i2, int i3, int i4, int i5) {
                    a.this.f18086p.f17989k = true;
                    cVar.a(i2, i3, i4, i5);
                }
            } : gVar;
        }

        final void a(sg.bigo.ads.ad.a.c cVar, View view, View view2, int i2, sg.bigo.ads.core.adview.g gVar) {
            if (view.getTag() != null) {
                sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Error that touch view exists another tag.");
            }
            view.setTag(R.id.content, "TouchView");
            view2.setTag(Integer.valueOf(i2));
            if (gVar != null) {
                this.f18087q.put(view2, gVar);
            }
            a(cVar, view, view2, gVar, this.f18071a);
        }
    }

    public class b {

        /* renamed from: a, reason: collision with root package name */
        boolean f18101a = false;

        public b() {
        }

        private void b(Runnable runnable) {
            j.b(j.this);
            sg.bigo.ads.common.f.c.a(2, runnable);
        }

        public final boolean a() {
            if (j.this.f17985g && !this.f18101a) {
                this.f18101a = true;
                Runnable runnable = j.this.f17997s;
                if (runnable != null) {
                    sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Show mid page due to close button pressed in main page.");
                    b(runnable);
                    return true;
                }
            }
            return false;
        }

        final boolean a(Runnable runnable) {
            if (j.this.f17985g && !this.f18101a) {
                this.f18101a = true;
                Runnable runnable2 = j.this.f17997s;
                if (runnable2 == null && j.this.f17996r != null) {
                    sg.bigo.ads.common.f.c.a(j.this.f17996r);
                    runnable2 = j.this.f17996r;
                    j.this.f17997s = runnable2;
                }
                if (runnable2 != null) {
                    sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Show mid page due to video completion.");
                    j.this.t = runnable;
                    b(runnable2);
                    return true;
                }
            }
            return false;
        }
    }

    static class c {

        /* renamed from: a, reason: collision with root package name */
        int f18103a;

        /* renamed from: b, reason: collision with root package name */
        int f18104b;

        /* renamed from: c, reason: collision with root package name */
        int f18105c;

        private c() {
        }

        /* synthetic */ c(byte b2) {
            this();
        }
    }

    static class d {

        /* renamed from: a, reason: collision with root package name */
        long f18106a;

        /* renamed from: b, reason: collision with root package name */
        boolean f18107b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f18108c;

        /* renamed from: d, reason: collision with root package name */
        private final Map<Integer, Long> f18109d;

        private d() {
            this.f18109d = new HashMap();
        }

        /* synthetic */ d(byte b2) {
            this();
        }

        public static int a(int i2, boolean z) {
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

        private static int a(String str, int i2) {
            return (str + i2).hashCode();
        }

        public final void a(sg.bigo.ads.api.core.c cVar, int i2, String str, int i3) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int a2 = a(str, i3);
            if (this.f18109d.get(Integer.valueOf(a2)) == null) {
                this.f18109d.put(Integer.valueOf(a2), Long.valueOf(SystemClock.elapsedRealtime()));
                sg.bigo.ads.core.d.a.a(cVar, a(i2, false), 1, String.valueOf(a2), 0L, false, 0, (String) null);
            }
        }

        public final void a(sg.bigo.ads.api.core.c cVar, int i2, String str, int i3, int i4, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int a2 = a(str, i3);
            Long l2 = this.f18109d.get(Integer.valueOf(a2));
            if (l2 == null) {
                return;
            }
            sg.bigo.ads.core.d.a.a(cVar, a(i2, false), 6, String.valueOf(a2), SystemClock.elapsedRealtime() - l2.longValue(), true, i4, str2);
        }

        public final void a(sg.bigo.ads.api.core.c cVar, boolean z, int i2, String str) {
            if (this.f18108c || this.f18106a <= 0) {
                return;
            }
            this.f18108c = true;
            sg.bigo.ads.core.d.a.a(cVar, a(1, z), 4, (String) null, SystemClock.elapsedRealtime() - this.f18106a, true, i2, str);
        }

        public final void b(sg.bigo.ads.api.core.c cVar, int i2, String str, int i3) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int a2 = a(str, i3);
            Long l2 = this.f18109d.get(Integer.valueOf(a2));
            if (l2 == null) {
                return;
            }
            sg.bigo.ads.core.d.a.a(cVar, a(i2, false), 5, String.valueOf(a2), SystemClock.elapsedRealtime() - l2.longValue(), false, 0, (String) null);
        }
    }

    public j(Context context, sg.bigo.ads.ad.a.c cVar, sg.bigo.ads.api.core.c cVar2, sg.bigo.ads.api.a.j jVar, Runnable runnable, Runnable runnable2, Runnable runnable3) {
        byte b2 = 0;
        this.v = new a(b2);
        this.w = new c(b2);
        this.x = new d(b2);
        this.f17979a = context;
        this.f17980b = cVar;
        this.f17981c = cVar2;
        this.f17982d = jVar;
        this.y = runnable;
        this.z = runnable2;
        this.A = runnable3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03ff  */
    /* JADX WARN: Type inference failed for: r0v56, types: [sg.bigo.ads.core.adview.g] */
    /* JADX WARN: Type inference failed for: r0v61, types: [sg.bigo.ads.core.adview.g] */
    /* JADX WARN: Type inference failed for: r0v66, types: [sg.bigo.ads.core.adview.g] */
    /* JADX WARN: Type inference failed for: r0v77, types: [sg.bigo.ads.core.adview.g] */
    /* JADX WARN: Type inference failed for: r47v0, types: [sg.bigo.ads.ad.interstitial.j] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.view.View a(android.content.Context r48, sg.bigo.ads.ad.a.c r49, final sg.bigo.ads.api.core.c r50, boolean r51) {
        /*
            Method dump skipped, instructions count: 1215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.j.a(android.content.Context, sg.bigo.ads.ad.a.c, sg.bigo.ads.api.core.c, boolean):android.view.View");
    }

    private FrameLayout a(Context context, View view, boolean z) {
        int i2;
        FrameLayout frameLayout = new FrameLayout(context);
        int i3 = this.w.f18104b;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, z ? -1 : -2);
        if (i3 == 1) {
            int a2 = sg.bigo.ads.common.utils.e.a(context, 10);
            layoutParams.topMargin = a2;
            layoutParams.bottomMargin = a2;
            layoutParams.leftMargin = a2;
            layoutParams.rightMargin = a2;
            i2 = 17;
        } else {
            layoutParams.topMargin = sg.bigo.ads.common.utils.e.a(context, 40);
            i2 = 80;
        }
        layoutParams.gravity = i2;
        frameLayout.addView(view, layoutParams);
        return frameLayout;
    }

    private static LinearLayout a(Context context, View view, int i2) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(sg.bigo.ads.common.utils.q.b("#F0F3F4", -7829368));
        ImageView imageView = new ImageView(context);
        imageView.setId(R.id.btn_close);
        imageView.setImageDrawable(sg.bigo.ads.common.utils.a.a(context, R.drawable.bigo_ad_ic_close_gray_light));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, 24), sg.bigo.ads.common.utils.e.a(context, 24), 21);
        layoutParams.rightMargin = sg.bigo.ads.common.utils.e.a(context, 20);
        frameLayout.addView(imageView, layoutParams);
        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(-1, sg.bigo.ads.common.utils.e.a(context, 48)));
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, i2));
        return linearLayout;
    }

    private void a(Context context, View view, sg.bigo.ads.ad.a.c cVar, AutoNextLineLinearLayout autoNextLineLinearLayout, String[] strArr) {
        for (String str : strArr) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    TextView textView = new TextView(context);
                    textView.setText(str);
                    textView.setTextColor(sg.bigo.ads.common.utils.q.b("#5F6367", -7829368));
                    textView.setTextSize(13.0f);
                    textView.setPadding(sg.bigo.ads.common.utils.e.a(context, 12), sg.bigo.ads.common.utils.e.a(context, 5), sg.bigo.ads.common.utils.e.a(context, 12), sg.bigo.ads.common.utils.e.a(context, 5));
                    textView.setGravity(17);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(-1);
                    gradientDrawable.setStroke(sg.bigo.ads.common.utils.e.a(context, 1), sg.bigo.ads.common.utils.q.b("#DBDDE0", -7829368));
                    gradientDrawable.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 14));
                    textView.setBackground(gradientDrawable);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, sg.bigo.ads.common.utils.e.a(context, 28));
                    layoutParams.topMargin = sg.bigo.ads.common.utils.e.a(context, 12);
                    layoutParams.rightMargin = sg.bigo.ads.common.utils.e.a(context, 12);
                    a(view, textView, 27, cVar, cVar);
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
    private void a(Context context, ViewGroup viewGroup, sg.bigo.ads.ad.a.c cVar, final sg.bigo.ads.api.core.c cVar2, String[] strArr) {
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
                final int a2 = sg.bigo.ads.common.utils.e.a(context, 200);
                final RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(context);
                roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 4));
                roundedFrameLayout.setStrokeWidth(sg.bigo.ads.common.utils.e.a(context, 1));
                roundedFrameLayout.setStrokeColor(sg.bigo.ads.common.utils.q.b("#08000000", -7829368));
                final AdImageView adImageView = new AdImageView(context);
                adImageView.setBackgroundColor(sg.bigo.ads.common.utils.q.b("#FFE1E1E6", -7829368));
                adImageView.setImageDrawable(sg.bigo.ads.common.utils.a.a(context, R.drawable.bigo_ad_icon_default_only_icon));
                this.x.a(cVar2, 2, str, i2);
                LinearLayout linearLayout3 = linearLayout2;
                final int i3 = i2;
                sg.bigo.ads.common.h.e eVar = new sg.bigo.ads.common.h.e() { // from class: sg.bigo.ads.ad.interstitial.j.9
                    @Override // sg.bigo.ads.common.h.e
                    public final void a(int i4, String str2, String str3) {
                        j.this.x.a(cVar2, 2, str, i3, i4, str2);
                    }

                    @Override // sg.bigo.ads.common.h.e
                    public final void a(Bitmap bitmap, sg.bigo.ads.common.h.d dVar) {
                        ViewGroup.LayoutParams layoutParams;
                        adImageView.setBackground(null);
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        if (width > 0 && height > 0 && (layoutParams = roundedFrameLayout.getLayoutParams()) != null) {
                            layoutParams.width = (width * a2) / height;
                        }
                        adImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        j.this.x.b(cVar2, 2, str, i3);
                    }
                };
                adImageView.a(eVar);
                arrayList.add(eVar);
                a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.10
                    @Override // java.lang.Runnable
                    public final void run() {
                        adImageView.a();
                    }
                });
                adImageView.a(str, cVar2.aa());
                roundedFrameLayout.addView(adImageView, new FrameLayout.LayoutParams(-1, -1));
                a(viewGroup, roundedFrameLayout, 5, cVar, this.v.f18073c ? cVar : this.v.f18088r);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, 100), a2);
                layoutParams.leftMargin = i2 == 0 ? sg.bigo.ads.common.utils.e.a(context, 20) : sg.bigo.ads.common.utils.e.a(context, 12);
                strArr2 = strArr;
                if (i2 + 1 == strArr2.length) {
                    layoutParams.rightMargin = sg.bigo.ads.common.utils.e.a(context, 20);
                }
                linearLayout = linearLayout3;
                linearLayout.addView(roundedFrameLayout, layoutParams);
            }
            a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.11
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
        a(viewGroup, viewGroup, 18, cVar, this.v.f18074d ? cVar : this.v.f18088r);
        viewGroup.addView(linearLayout4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, View view2, int i2, sg.bigo.ads.ad.a.c cVar, sg.bigo.ads.core.adview.g gVar) {
        a aVar = this.v;
        aVar.a(cVar, view, view2, i2, aVar.a(cVar, gVar));
    }

    private void a(Runnable runnable) {
        this.L.add(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ void a(sg.bigo.ads.ad.interstitial.j r18, final android.content.Context r19, final sg.bigo.ads.ad.a.c r20, final sg.bigo.ads.api.core.c r21) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.j.a(sg.bigo.ads.ad.interstitial.j, android.content.Context, sg.bigo.ads.ad.a.c, sg.bigo.ads.api.core.c):void");
    }

    static /* synthetic */ void a(j jVar, final Context context, final sg.bigo.ads.ad.a.c cVar, final sg.bigo.ads.api.core.c cVar2, int i2) {
        sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Notify mid page content view render failed, try next render way.");
        jVar.f17992n = i2;
        sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.16
            @Override // java.lang.Runnable
            public final void run() {
                j.a(j.this, context, cVar, cVar2);
            }
        });
    }

    private void a(sg.bigo.ads.api.core.c cVar) {
        sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "All render way failed.");
        this.f17986h = true;
        sg.bigo.ads.core.d.a.a(cVar, "0", d.a(this.f17991m, this.f17990l), this.f17992n);
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [sg.bigo.ads.core.adview.g] */
    /* JADX WARN: Type inference failed for: r0v15, types: [sg.bigo.ads.core.adview.g] */
    static /* synthetic */ boolean a(j jVar) {
        String str;
        final Context context = jVar.f17979a;
        final sg.bigo.ads.ad.a.c cVar = jVar.f17980b;
        final sg.bigo.ads.api.core.c cVar2 = jVar.f17981c;
        if (jVar.a(context, cVar, cVar2, jVar.f17982d)) {
            final int i2 = jVar.f17991m;
            final boolean z = jVar.f17990l;
            sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Try show mid page.");
            View view = jVar.C;
            boolean z2 = jVar.D;
            boolean z3 = jVar.f17986h;
            if (z2 && view != null) {
                StringBuilder sb = new StringBuilder("Show mid page content, render way: ");
                sb.append(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? "UNKNOWN" : "LOADING" : "FALLBACK" : "IMAGE" : "NATIVE" : "WEB_VIEW");
                sb.append(".");
                sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", sb.toString());
                if (jVar.i()) {
                    boolean z4 = jVar.f17991m == 3;
                    final FrameLayout a2 = jVar.a(context, jVar.b(context, view, z4), z4);
                    jVar.E = true;
                    if (cVar2 instanceof sg.bigo.ads.api.core.n) {
                        ((sg.bigo.ads.api.core.n) cVar2).e(d.a(i2, z));
                    }
                    sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.19
                        @Override // java.lang.Runnable
                        public final void run() {
                            j jVar2 = j.this;
                            Context context2 = context;
                            sg.bigo.ads.api.core.c cVar3 = cVar2;
                            FrameLayout frameLayout = a2;
                            if (!jVar2.f17988j) {
                                jVar2.a(context2, cVar3, frameLayout);
                                jVar2.f17983e = frameLayout;
                                return;
                            }
                            FrameLayout frameLayout2 = jVar2.f17984f;
                            if (frameLayout2 != null) {
                                frameLayout2.removeAllViews();
                                jVar2.a(frameLayout);
                                frameLayout2.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                            }
                            jVar2.f17983e = frameLayout2;
                            jVar2.f17988j = false;
                            if ((cVar3 instanceof sg.bigo.ads.api.core.n) && jVar2.f17993o == 0) {
                                jVar2.f17993o = SystemClock.elapsedRealtime();
                                ((sg.bigo.ads.api.core.n) cVar3).b(jVar2.f17993o);
                            }
                            sg.bigo.ads.core.d.a.a(cVar3, "1", d.a(jVar2.f17991m, jVar2.f17990l), jVar2.f17992n);
                        }
                    });
                }
                return true;
            }
            if (z3) {
                str = "Failed to show mid page due to unavailable.";
            } else {
                if (!z2 && view != null) {
                    sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Show mid page loading.");
                    if (jVar.i()) {
                        final FrameLayout frameLayout = new FrameLayout(context);
                        View a3 = sg.bigo.ads.common.utils.a.a(context, R.layout.bigo_ad_layout_interstitial_mid_page_loading_view, null, false);
                        if (a3 != null) {
                            jVar.f17988j = true;
                            FrameLayout a4 = jVar.a(context, (View) jVar.b(context, a(context, a3, -1), true), true);
                            frameLayout.addView(a4, new FrameLayout.LayoutParams(-1, -1));
                            jVar.a(a3, a3, 18, cVar, jVar.v.f18072b ? cVar : jVar.v.f18088r);
                            jVar.a(a4, a4, 18, cVar, jVar.v.f18072b ? cVar : jVar.v.f18088r);
                            jVar.f17984f = frameLayout;
                            if (cVar2 instanceof sg.bigo.ads.api.core.n) {
                                ((sg.bigo.ads.api.core.n) cVar2).e(6);
                            }
                            jVar.f17991m = 5;
                            sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.22
                                @Override // java.lang.Runnable
                                public final void run() {
                                    j.this.a(context, cVar2, frameLayout);
                                }
                            });
                        }
                    }
                    return true;
                }
                str = "Failed to show mid page due to unknown reason.";
            }
            sg.bigo.ads.common.k.a.a(0, "InterstitialMidPageRenderer", str);
        }
        return false;
    }

    private FrameLayout b(Context context, View view, boolean z) {
        int i2 = this.w.f18104b;
        RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(context);
        if (i2 == 1) {
            roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 12));
        } else {
            roundedFrameLayout.a(sg.bigo.ads.common.utils.e.a(context, 12), sg.bigo.ads.common.utils.e.a(context, 12), sg.bigo.ads.common.utils.e.a(context, 0), sg.bigo.ads.common.utils.e.a(context, 0));
        }
        roundedFrameLayout.addView(view, new FrameLayout.LayoutParams(-1, z ? -1 : -2));
        return roundedFrameLayout;
    }

    static /* synthetic */ void b(j jVar) {
        jVar.f17996r = null;
        jVar.f17997s = null;
    }

    private boolean b(FrameLayout frameLayout) {
        int i2;
        final View findViewById = frameLayout.findViewById(R.id.btn_close);
        if (findViewById == null) {
            return false;
        }
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.interstitial.j.20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.this.d();
            }
        });
        sg.bigo.ads.api.a.j jVar = this.f17982d;
        if (jVar != null) {
            i2 = jVar.a("mid_page.force_staying_time");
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
        sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.21
            @Override // java.lang.Runnable
            public final void run() {
                findViewById.setVisibility(0);
            }
        }, i2 * 1000);
        return true;
    }

    private void h() {
        Runnable runnable;
        if (this.u.f18101a) {
            if ((this.E || this.f17988j) && this.F && (runnable = this.A) != null) {
                runnable.run();
                this.A = null;
            }
        }
    }

    private boolean i() {
        return (!this.f17985g || this.E || this.f17987i) ? false : true;
    }

    final void a() {
        if (this.K != null || this.G <= 0) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.12
            @Override // java.lang.Runnable
            public final void run() {
                j jVar = j.this;
                jVar.f17986h = true;
                jVar.g();
            }
        };
        this.K = runnable;
        sg.bigo.ads.common.f.c.a(2, runnable, this.G);
    }

    final void a(int i2, boolean z) {
        sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Notify mid page content view rendered.");
        this.D = true;
        this.f17991m = i2;
        this.f17990l = z;
        if (this.f17988j) {
            sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Loading page is showing, turn to show mid page.");
            sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.15
                @Override // java.lang.Runnable
                public final void run() {
                    j.a(j.this);
                }
            });
        }
    }

    final void a(long j2) {
        Runnable runnable = this.f17996r;
        this.I = SystemClock.elapsedRealtime();
        sg.bigo.ads.common.f.c.a(runnable);
        sg.bigo.ads.common.f.c.a(2, runnable, j2);
    }

    final void a(Context context, sg.bigo.ads.api.core.c cVar, final FrameLayout frameLayout) {
        boolean a2 = a(frameLayout);
        if ((cVar instanceof sg.bigo.ads.api.core.n) && this.f17993o == 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f17993o = elapsedRealtime;
            ((sg.bigo.ads.api.core.n) cVar).b(elapsedRealtime);
        }
        sg.bigo.ads.core.d.a.a(cVar, "1", d.a(this.f17991m, this.f17990l), this.f17992n);
        AlertDialog create = new AlertDialog.Builder(context).setCancelable(!a2).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: sg.bigo.ads.ad.interstitial.j.23
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                j.this.f17987i = true;
                j.this.f17988j = false;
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
        this.B = create;
        frameLayout.setVisibility(4);
        frameLayout.post(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.2
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = j.this.w.f18104b;
                frameLayout.setVisibility(0);
                if (i2 == 1) {
                    sg.bigo.ads.ad.interstitial.b.d(frameLayout);
                } else {
                    sg.bigo.ads.ad.interstitial.b.a(frameLayout, 400L, new b.a());
                }
            }
        });
        Runnable runnable = this.y;
        if (runnable != null) {
            runnable.run();
            this.y = null;
            this.F = true;
        }
    }

    final boolean a(Context context, sg.bigo.ads.ad.a.c cVar, sg.bigo.ads.api.core.c cVar2, sg.bigo.ads.api.a.j jVar) {
        String str;
        if (context == null) {
            str = "Invalid context.";
        } else if (cVar == null) {
            str = "Invalid native ad.";
        } else if (cVar2 == null) {
            str = "Invalid adData.";
        } else if (jVar == null) {
            str = "Invalid style config.";
        } else {
            if (!this.E) {
                return true;
            }
            str = "Mid page has been shown.";
        }
        sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", str);
        return false;
    }

    final boolean a(FrameLayout frameLayout) {
        final View findViewById = frameLayout.findViewById(R.id.btn_cta);
        if (findViewById != null && this.v.f18075e) {
            sg.bigo.ads.ad.interstitial.b.e(findViewById);
            a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.3
                @Override // java.lang.Runnable
                public final void run() {
                    findViewById.clearAnimation();
                }
            });
        }
        return b(frameLayout);
    }

    public final void b() {
        sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Mid page resume.");
        if (this.f17989k) {
            sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Dismiss page after click.");
            sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.j.17
                @Override // java.lang.Runnable
                public final void run() {
                    j.this.e();
                }
            });
        } else {
            if (!this.J || this.f17995q <= 0 || this.f17996r == null) {
                return;
            }
            this.J = false;
            sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Resume show task for " + this.f17995q + " ms.");
            a(this.f17995q);
        }
    }

    public final void c() {
        Runnable runnable = this.f17996r;
        if (this.J || this.f17995q <= 0 || runnable == null) {
            return;
        }
        this.J = true;
        sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Pause show task.");
        sg.bigo.ads.common.f.c.a(runnable);
        this.f17995q -= SystemClock.elapsedRealtime() - this.I;
    }

    final void d() {
        int i2 = this.w.f18104b;
        final FrameLayout frameLayout = this.f17988j ? this.f17984f : this.f17983e;
        if (frameLayout == null) {
            e();
            return;
        }
        b.a aVar = new b.a() { // from class: sg.bigo.ads.ad.interstitial.j.18
            @Override // sg.bigo.ads.common.utils.b.a, android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                frameLayout.clearAnimation();
                frameLayout.setVisibility(8);
                j.this.e();
            }
        };
        if (i2 != 1) {
            sg.bigo.ads.ad.interstitial.b.b(frameLayout, aVar);
            return;
        }
        AnimationSet animationSet = new AnimationSet(true);
        Interpolator a2 = sg.bigo.ads.common.utils.b.a(2);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(200L);
        alphaAnimation.setInterpolator(a2);
        animationSet.addAnimation(alphaAnimation);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.1f, 1.0f, 0.1f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(300L);
        alphaAnimation.setInterpolator(a2);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setAnimationListener(aVar);
        frameLayout.startAnimation(animationSet);
    }

    final void e() {
        if (this.B != null) {
            sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Dismiss mid page.");
            this.B.dismiss();
            this.B = null;
            f();
            h();
        }
        g();
    }

    final void f() {
        Runnable runnable;
        if (!this.F || (runnable = this.z) == null) {
            return;
        }
        runnable.run();
        this.y = null;
    }

    final void g() {
        sg.bigo.ads.common.k.a.a(0, 3, "InterstitialMidPageRenderer", "Mid page clean unused resource.");
        Iterator<Runnable> it = this.L.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.L.clear();
        Runnable runnable = this.f17996r;
        if (runnable != null) {
            sg.bigo.ads.common.f.c.a(runnable);
        }
        Runnable runnable2 = this.K;
        if (runnable2 != null) {
            sg.bigo.ads.common.f.c.a(runnable2);
        }
        this.f17996r = null;
        this.f17997s = null;
        this.f17987i = true;
        this.f17983e = null;
    }
}
