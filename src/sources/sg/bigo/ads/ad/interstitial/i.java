package sg.bigo.ads.ad.interstitial;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.Opcodes;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.e;
import sg.bigo.ads.api.core.n;
import sg.bigo.ads.common.utils.b;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.common.view.RoundedFrameLayout;

/* loaded from: classes4.dex */
public final class i<T extends sg.bigo.ads.ad.interstitial.e> {

    /* renamed from: a, reason: collision with root package name */
    final i<T>.c f17885a;

    /* renamed from: b, reason: collision with root package name */
    final sg.bigo.ads.ad.interstitial.c<T> f17886b;

    /* renamed from: c, reason: collision with root package name */
    final sg.bigo.ads.ad.a.b f17887c;

    /* renamed from: d, reason: collision with root package name */
    final sg.bigo.ads.api.a.j f17888d;

    /* renamed from: e, reason: collision with root package name */
    final Context f17889e;

    /* renamed from: f, reason: collision with root package name */
    final b f17890f;

    /* renamed from: g, reason: collision with root package name */
    FrameLayout f17891g;

    /* renamed from: h, reason: collision with root package name */
    TextView f17892h;

    /* renamed from: i, reason: collision with root package name */
    RoundedFrameLayout f17893i;

    /* renamed from: j, reason: collision with root package name */
    RoundedFrameLayout f17894j;

    /* renamed from: k, reason: collision with root package name */
    i<T>.e f17895k;

    /* renamed from: l, reason: collision with root package name */
    d f17896l;

    /* renamed from: n, reason: collision with root package name */
    final a f17898n;

    /* renamed from: o, reason: collision with root package name */
    final a f17899o;

    /* renamed from: q, reason: collision with root package name */
    f f17901q;

    /* renamed from: r, reason: collision with root package name */
    View f17902r;

    /* renamed from: m, reason: collision with root package name */
    boolean f17897m = false;

    /* renamed from: p, reason: collision with root package name */
    final List<Object> f17900p = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    private boolean f17903s = false;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        int f17959a;

        /* renamed from: b, reason: collision with root package name */
        int f17960b;

        /* renamed from: c, reason: collision with root package name */
        long f17961c;

        /* renamed from: d, reason: collision with root package name */
        long[] f17962d;

        /* renamed from: e, reason: collision with root package name */
        boolean f17963e;

        private a() {
            this.f17959a = 0;
            this.f17960b = 3;
            this.f17961c = -1L;
            this.f17962d = new long[5];
            this.f17963e = false;
        }

        /* synthetic */ a(byte b2) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        final void a(int r8, int r9, boolean r10) {
            /*
                r7 = this;
                if (r8 < 0) goto L40
                long[] r0 = r7.f17962d
                int r1 = r0.length
                if (r8 < r1) goto L8
                goto L40
            L8:
                boolean r1 = r7.f17963e
                if (r1 != 0) goto L10
                r7.f17959a = r8
                r7.f17960b = r9
            L10:
                r2 = 1
                if (r9 != r2) goto L1a
                long r9 = android.os.SystemClock.elapsedRealtime()
                r0[r8] = r9
                return
            L1a:
                r0 = 2
                if (r1 == 0) goto L2d
                long r3 = r7.f17961c
                r5 = -1
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L29
                if (r10 == 0) goto L3a
                if (r9 != r0) goto L3a
            L29:
                r7.f17959a = r8
                r7.f17960b = r9
            L2d:
                long r3 = android.os.SystemClock.elapsedRealtime()
                long[] r10 = r7.f17962d
                r5 = r10[r8]
                long r3 = r3 - r5
                r7.f17961c = r3
                r10[r8] = r3
            L3a:
                if (r9 != r0) goto L3d
                goto L3e
            L3d:
                r2 = 0
            L3e:
                r7.f17963e = r2
            L40:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.ad.interstitial.i.a.a(int, int, boolean):void");
        }
    }

    public interface b {
        void a(sg.bigo.ads.ad.a.d dVar);
    }

    class c {

        /* renamed from: a, reason: collision with root package name */
        long f17964a;

        /* renamed from: b, reason: collision with root package name */
        long f17965b;

        /* renamed from: c, reason: collision with root package name */
        long f17966c;

        private c() {
        }

        /* synthetic */ c(i iVar, byte b2) {
            this();
        }

        static void a(String str) {
            sg.bigo.ads.core.d.a.a(1006, 10205, str);
        }

        static void a(sg.bigo.ads.ad.a.d dVar, int i2) {
            sg.bigo.ads.core.d.a.a(dVar == null ? null : dVar.t(), false, 0, i2, false, -1L, -1, -1, -1L, -1, -1, -1L);
        }

        final void a(sg.bigo.ads.ad.a.d dVar, int i2, boolean z) {
            sg.bigo.ads.core.d.a.a(dVar == null ? null : dVar.t(), false, 2, i2, z, (SystemClock.elapsedRealtime() - this.f17964a) - this.f17966c, i.this.f17898n.f17959a, i.this.f17898n.f17960b, i.this.f17898n.f17961c, i.this.f17899o.f17959a, i.this.f17899o.f17960b, i.this.f17899o.f17961c);
        }
    }

    static class d {

        /* renamed from: a, reason: collision with root package name */
        ArgbEvaluator f17968a;

        /* renamed from: b, reason: collision with root package name */
        GradientDrawable f17969b;

        /* renamed from: c, reason: collision with root package name */
        Integer f17970c;

        /* renamed from: d, reason: collision with root package name */
        Integer f17971d;

        private d() {
            this.f17968a = new ArgbEvaluator();
        }

        /* synthetic */ d(byte b2) {
            this();
        }
    }

    class e {

        /* renamed from: a, reason: collision with root package name */
        final sg.bigo.ads.common.utils.n f17972a;

        e(int i2) {
            final long j2 = i2 * 1000;
            this.f17972a = new sg.bigo.ads.common.utils.n(j2) { // from class: sg.bigo.ads.ad.interstitial.i.e.1
                @Override // sg.bigo.ads.common.utils.n
                public final void a() {
                    sg.bigo.ads.ad.a.b bVar = i.this.f17887c;
                    List<sg.bigo.ads.ad.a.d> s2 = bVar.s();
                    sg.bigo.ads.ad.a.d dVar = (s2 == null || !s2.contains(bVar.f17540n)) ? null : bVar.f17540n;
                    if (dVar != null) {
                        i.this.a(true, i.this.f17893i, dVar, 1, false, false);
                        return;
                    }
                    sg.bigo.ads.ad.a.b bVar2 = i.this.f17887c;
                    List<sg.bigo.ads.ad.a.d> s3 = bVar2.s();
                    sg.bigo.ads.ad.a.d dVar2 = (s3 == null || !s3.contains(bVar2.f17541o)) ? null : bVar2.f17541o;
                    if (dVar2 != null) {
                        i.this.a(true, i.this.f17894j, dVar2, 2, false, false);
                    } else {
                        i.this.f17890f.a(null);
                        c.a("Error finish");
                    }
                }

                @Override // sg.bigo.ads.common.utils.n
                public final void a(final long j3) {
                    sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.e.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            TextView textView = i.this.f17892h;
                            if (textView != null) {
                                textView.setText(textView.getContext().getString(R.string.bigo_ad_double_video_count_down, Long.valueOf((j3 + 900) / 1000)));
                            }
                            d dVar = i.this.f17896l;
                            if (dVar == null || dVar.f17969b == null) {
                                return;
                            }
                            float f2 = (j3 * 1.0f) / j2;
                            dVar.f17969b.setColors(new int[]{((Integer) dVar.f17968a.evaluate(f2, dVar.f17970c, dVar.f17971d)).intValue(), ((Integer) dVar.f17968a.evaluate(f2, dVar.f17971d, dVar.f17970c)).intValue()});
                        }
                    });
                }
            };
        }
    }

    public i(Context context, sg.bigo.ads.ad.a.b bVar, sg.bigo.ads.ad.interstitial.c<T> cVar, b bVar2) {
        byte b2 = 0;
        this.f17885a = new c(this, b2);
        this.f17898n = new a(b2);
        this.f17899o = new a(b2);
        this.f17889e = context;
        this.f17886b = cVar;
        this.f17887c = bVar;
        this.f17890f = bVar2;
        sg.bigo.ads.ad.a.d dVar = bVar.f17540n;
        this.f17888d = dVar == null ? null : dVar.t().c();
    }

    private void a(View view, final sg.bigo.ads.ad.a.d dVar) {
        if (view == null) {
            a(dVar, true);
            return;
        }
        sg.bigo.ads.ad.interstitial.b.c(view, new b.a() { // from class: sg.bigo.ads.ad.interstitial.i.3
            @Override // sg.bigo.ads.common.utils.b.a, android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                i.this.a(dVar, false);
                FrameLayout frameLayout = i.this.f17891g;
                if (frameLayout != null) {
                    sg.bigo.ads.ad.interstitial.b.a(frameLayout, 1.0f, 0.0f, new b.a() { // from class: sg.bigo.ads.ad.interstitial.i.3.1
                        @Override // sg.bigo.ads.common.utils.b.a, android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation2) {
                            i.this.a();
                        }
                    });
                }
            }
        });
        RoundedFrameLayout roundedFrameLayout = this.f17893i;
        if (view == roundedFrameLayout) {
            roundedFrameLayout = this.f17894j;
        }
        if (roundedFrameLayout != null) {
            sg.bigo.ads.ad.interstitial.b.a(roundedFrameLayout, 1.0f, 0.0f, null);
        }
    }

    static /* synthetic */ void a(i iVar, final Context context, final AdImageView adImageView, final ImageView imageView, final Bitmap bitmap) {
        sg.bigo.ads.common.f.c.a(3, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.2
            @Override // java.lang.Runnable
            public final void run() {
                final Bitmap a2 = sg.bigo.ads.common.utils.d.a(context, bitmap);
                sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (a2 != null) {
                            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            imageView.setImageBitmap(a2);
                        }
                        adImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        adImageView.setBackground(null);
                        adImageView.setImageBitmap(bitmap);
                    }
                });
            }
        });
    }

    private void b() {
        this.f17897m = true;
        this.f17900p.clear();
    }

    final void a() {
        u.a(this.f17891g);
        b();
    }

    final void a(final Context context, final RoundedFrameLayout roundedFrameLayout, final sg.bigo.ads.ad.a.d dVar, String str, final a aVar) {
        final sg.bigo.ads.api.core.n t = dVar.t();
        n.a ac = t.ac();
        final String a2 = ac == null ? null : ac.a();
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.bottomMargin = sg.bigo.ads.common.utils.e.a(context, 32);
        roundedFrameLayout.addView(frameLayout, layoutParams);
        final ImageView imageView = new ImageView(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        final AdImageView adImageView = new AdImageView(context);
        frameLayout.addView(adImageView, new FrameLayout.LayoutParams(-1, -1));
        adImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        adImageView.setBackgroundColor(sg.bigo.ads.common.utils.q.b("#FFE1E1E6", -7829368));
        adImageView.setImageDrawable(sg.bigo.ads.common.utils.a.a(context, R.drawable.bigo_ad_icon_default_only_icon));
        if (TextUtils.isEmpty(str) || !URLUtil.isNetworkUrl(str)) {
            final boolean[] zArr = {false};
            String aB = t.aB();
            final String ae = t.ae();
            sg.bigo.ads.common.h.e eVar = new sg.bigo.ads.common.h.e() { // from class: sg.bigo.ads.ad.interstitial.i.7
                @Override // sg.bigo.ads.common.h.e
                public final void a(int i2, String str2, String str3) {
                    aVar.a(1, 0, true);
                    if (TextUtils.isEmpty(ae) || !URLUtil.isNetworkUrl(ae)) {
                        return;
                    }
                    sg.bigo.ads.common.h.e eVar2 = new sg.bigo.ads.common.h.e() { // from class: sg.bigo.ads.ad.interstitial.i.7.1
                        @Override // sg.bigo.ads.common.h.e
                        public final void a(int i3, String str4, String str5) {
                            aVar.a(3, 0, true);
                        }

                        @Override // sg.bigo.ads.common.h.e
                        public final void a(Bitmap bitmap, sg.bigo.ads.common.h.d dVar2) {
                            aVar.a(3, 2, true);
                            zArr[0] = true;
                            i.a(i.this, context, adImageView, imageView, bitmap);
                        }
                    };
                    i.this.f17900p.add(eVar2);
                    aVar.a(3, 1, true);
                    sg.bigo.ads.common.h.c.a(ae, t.aa(), eVar2);
                }

                @Override // sg.bigo.ads.common.h.e
                public final void a(Bitmap bitmap, sg.bigo.ads.common.h.d dVar2) {
                    aVar.a(1, 2, true);
                    zArr[0] = true;
                    i.a(i.this, context, adImageView, imageView, bitmap);
                }
            };
            aVar.a(1, 1, true);
            if (TextUtils.isEmpty(aB) || !URLUtil.isNetworkUrl(aB)) {
                eVar.a(0, "", "");
            } else {
                this.f17900p.add(eVar);
                sg.bigo.ads.common.h.c.a(aB, t.aa(), eVar);
            }
            String b2 = (TextUtils.isEmpty(a2) || !URLUtil.isNetworkUrl(a2)) ? sg.bigo.ads.common.j.b(t.au()) : a2;
            final String str2 = b2;
            String str3 = b2;
            sg.bigo.ads.common.h.e eVar2 = new sg.bigo.ads.common.h.e() { // from class: sg.bigo.ads.ad.interstitial.i.8
                @Override // sg.bigo.ads.common.h.e
                public final void a(int i2, String str4, String str5) {
                    aVar.a(TextUtils.equals(str2, a2) ? 2 : 4, 0, false);
                }

                @Override // sg.bigo.ads.common.h.e
                public final void a(Bitmap bitmap, sg.bigo.ads.common.h.d dVar2) {
                    aVar.a(TextUtils.equals(str2, a2) ? 2 : 4, 2, false);
                    if (zArr[0]) {
                        return;
                    }
                    i.a(i.this, context, adImageView, imageView, bitmap);
                }
            };
            if (!TextUtils.isEmpty(str3) && URLUtil.isNetworkUrl(str3)) {
                aVar.a(TextUtils.equals(str3, a2) ? 2 : 4, 1, false);
                this.f17900p.add(eVar2);
                sg.bigo.ads.common.h.c.a(str3, t.aa(), eVar2);
            }
        } else {
            int i2 = TextUtils.equals(str, t.aB()) ? 1 : TextUtils.equals(str, t.ae()) ? 3 : 0;
            aVar.a(i2, 1, true);
            final int i3 = i2;
            sg.bigo.ads.common.h.e eVar3 = new sg.bigo.ads.common.h.e() { // from class: sg.bigo.ads.ad.interstitial.i.6
                @Override // sg.bigo.ads.common.h.e
                public final void a(int i4, String str4, String str5) {
                    aVar.a(i3, 0, true);
                }

                @Override // sg.bigo.ads.common.h.e
                public final void a(Bitmap bitmap, sg.bigo.ads.common.h.d dVar2) {
                    i.a(i.this, context, adImageView, imageView, bitmap);
                    aVar.a(i3, 2, true);
                }
            };
            this.f17900p.add(eVar3);
            sg.bigo.ads.common.h.c.a(str, t.aa(), eVar3);
        }
        RoundedFrameLayout roundedFrameLayout2 = new RoundedFrameLayout(context);
        roundedFrameLayout2.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 6));
        roundedFrameLayout.addView(roundedFrameLayout2, new FrameLayout.LayoutParams(-1, sg.bigo.ads.common.utils.e.a(context, 44), 80));
        View view = new View(context);
        view.setBackgroundColor(-1);
        roundedFrameLayout2.addView(view, new FrameLayout.LayoutParams(-1, -1));
        final ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(a2) && URLUtil.isNetworkUrl(a2)) {
            arrayList.add(a2);
        }
        String aB2 = t.aB();
        if (!TextUtils.isEmpty(aB2) && URLUtil.isNetworkUrl(aB2)) {
            arrayList.add(aB2);
        }
        String ae2 = t.ae();
        if (!TextUtils.isEmpty(ae2) && URLUtil.isNetworkUrl(ae2)) {
            arrayList.add(ae2);
        }
        String b3 = sg.bigo.ads.common.j.b(t.au());
        if (!TextUtils.isEmpty(b3)) {
            arrayList.add(b3);
        }
        if (arrayList.size() > 0) {
            String str4 = (String) arrayList.remove(0);
            final RoundedFrameLayout roundedFrameLayout3 = new RoundedFrameLayout(context);
            roundedFrameLayout3.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 4));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, 44), sg.bigo.ads.common.utils.e.a(context, 44), 83);
            layoutParams2.leftMargin = sg.bigo.ads.common.utils.e.a(context, 12);
            layoutParams2.bottomMargin = sg.bigo.ads.common.utils.e.a(context, 10);
            roundedFrameLayout.addView(roundedFrameLayout3, layoutParams2);
            final AdImageView adImageView2 = new AdImageView(context);
            roundedFrameLayout3.addView(adImageView2, new FrameLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, 44), sg.bigo.ads.common.utils.e.a(context, 44), 17));
            sg.bigo.ads.common.h.e eVar4 = new sg.bigo.ads.common.h.e() { // from class: sg.bigo.ads.ad.interstitial.i.9
                @Override // sg.bigo.ads.common.h.e
                public final void a(int i4, String str5, String str6) {
                    if (i.this.f17897m) {
                        return;
                    }
                    sg.bigo.ads.common.f.c.b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.9.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (i.this.f17897m || arrayList.size() <= 0) {
                                return;
                            }
                            adImageView2.a((String) arrayList.remove(0), t.aa());
                        }
                    });
                }

                @Override // sg.bigo.ads.common.h.e
                public final void a(Bitmap bitmap, sg.bigo.ads.common.h.d dVar2) {
                    if (i.this.f17897m) {
                        return;
                    }
                    roundedFrameLayout3.setShadowColor(sg.bigo.ads.common.utils.q.b("#50000000", -1));
                    roundedFrameLayout3.setShadowRadius(sg.bigo.ads.common.utils.e.a(context, 4));
                }
            };
            this.f17900p.add(eVar4);
            adImageView2.a(eVar4);
            adImageView2.a(str4, t.aa());
        }
        TextView textView = new TextView(context);
        textView.setTextColor(sg.bigo.ads.common.utils.q.b("#333333", ViewCompat.MEASURED_STATE_MASK));
        textView.setTextSize(16.0f);
        textView.setSingleLine(true);
        textView.setGravity(16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, sg.bigo.ads.common.utils.e.a(context, 44), 83);
        layoutParams3.leftMargin = sg.bigo.ads.common.utils.e.a(context, 65);
        layoutParams3.rightMargin = sg.bigo.ads.common.utils.e.a(context, 52);
        roundedFrameLayout.addView(textView, layoutParams3);
        String title = dVar.getTitle();
        if (TextUtils.isEmpty(title)) {
            title = dVar.getDescription();
        }
        textView.setText(title);
        RoundedFrameLayout roundedFrameLayout4 = new RoundedFrameLayout(context);
        roundedFrameLayout4.setCornerRadius(sg.bigo.ads.common.utils.e.a(context, 14));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, 28), sg.bigo.ads.common.utils.e.a(context, 28), 85);
        layoutParams4.rightMargin = sg.bigo.ads.common.utils.e.a(context, 12);
        layoutParams4.bottomMargin = sg.bigo.ads.common.utils.e.a(context, 8);
        roundedFrameLayout.addView(roundedFrameLayout4, layoutParams4);
        View view2 = new View(context);
        roundedFrameLayout4.addView(view2, new FrameLayout.LayoutParams(-1, -1));
        Integer z = dVar.z();
        if (z == null) {
            z = Integer.valueOf(sg.bigo.ads.common.utils.q.b("#01B5FF", -16776961));
        }
        view2.setBackgroundColor(z.intValue());
        ImageView imageView2 = new ImageView(context);
        roundedFrameLayout4.addView(imageView2, new FrameLayout.LayoutParams(-1, -1));
        imageView2.setImageDrawable(sg.bigo.ads.common.utils.a.a(context, R.drawable.bigo_ic_double_video_small_play));
        FrameLayout frameLayout2 = this.f17891g;
        sg.bigo.ads.api.a.j jVar = this.f17888d;
        if (frameLayout2 != null) {
            sg.bigo.ads.ad.a.a.a(frameLayout2, roundedFrameLayout, 8, new sg.bigo.ads.core.adview.g() { // from class: sg.bigo.ads.ad.interstitial.i.10
                @Override // sg.bigo.ads.core.adview.g
                public final void a(int i4, int i5, int i6, int i7) {
                    i.this.a(true, roundedFrameLayout, dVar, dVar == i.this.f17887c.f17540n ? 1 : dVar == i.this.f17887c.f17541o ? 2 : 0, true, false);
                }
            }, jVar == null ? 0 : jVar.a("multi_ads.click_type"));
        }
        ImageView imageView3 = new ImageView(context);
        frameLayout.addView(imageView3, new FrameLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, 60), sg.bigo.ads.common.utils.e.a(context, 60), 17));
        imageView3.setImageDrawable(sg.bigo.ads.common.utils.a.a(context, R.drawable.bigo_ic_double_video_play));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout.addView(frameLayout3, new FrameLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, Opcodes.IF_ICMPNE), sg.bigo.ads.common.utils.e.a(context, Opcodes.IF_ICMPNE), 17));
        final ImageView imageView4 = new ImageView(context);
        frameLayout3.addView(imageView4, new FrameLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, 100), sg.bigo.ads.common.utils.e.a(context, 100), 85));
        imageView4.setImageDrawable(sg.bigo.ads.common.utils.a.a(context, R.drawable.bigo_ad_click_guide));
        final ImageView imageView5 = new ImageView(context);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(sg.bigo.ads.common.utils.e.a(context, 10), sg.bigo.ads.common.utils.e.a(context, 10), 85);
        layoutParams5.rightMargin = sg.bigo.ads.common.utils.e.a(context, 64);
        layoutParams5.bottomMargin = sg.bigo.ads.common.utils.e.a(context, 64);
        frameLayout3.addView(imageView5, layoutParams5);
        imageView5.setImageDrawable(sg.bigo.ads.common.utils.a.a(context, R.drawable.bigo_ad_click_ripple));
        int a3 = jVar.a("multi_ads.guided_click_gesture_show_time");
        int i4 = (a3 == 2 || a3 == 3) ? ((a3 * 2) - 1) * 1000 : 0;
        imageView4.setVisibility(8);
        imageView5.setVisibility(8);
        frameLayout3.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.11
            @Override // java.lang.Runnable
            public final void run() {
                if (i.this.f17897m) {
                    return;
                }
                imageView4.setVisibility(0);
                imageView5.setVisibility(0);
                sg.bigo.ads.ad.interstitial.b.a(imageView4, 0.0f, 1.0f, new b.a() { // from class: sg.bigo.ads.ad.interstitial.i.11.1
                    @Override // sg.bigo.ads.common.utils.b.a, android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        sg.bigo.ads.ad.interstitial.b.a(imageView4, imageView5, 0);
                    }
                });
            }
        }, i4);
    }

    final void a(sg.bigo.ads.ad.a.d dVar, boolean z) {
        if (z) {
            a();
        }
        this.f17890f.a(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(boolean z, View view, sg.bigo.ads.ad.a.d dVar, int i2, boolean z2, boolean z3) {
        if (this.f17903s) {
            return;
        }
        this.f17903s = true;
        if (z3) {
            c.a(dVar, i2);
        } else {
            this.f17885a.a(dVar, i2, z2);
        }
        if (z) {
            a(view, dVar);
        } else {
            a(dVar, true);
        }
    }
}
