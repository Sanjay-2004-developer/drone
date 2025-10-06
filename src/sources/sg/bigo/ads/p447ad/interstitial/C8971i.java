package sg.bigo.ads.p447ad.interstitial;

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
import sg.bigo.ads.C8922R;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.api.p454a.InterfaceC9000j;
import sg.bigo.ads.common.C9077j;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p467h.C9071c;
import sg.bigo.ads.common.p467h.C9072d;
import sg.bigo.ads.common.p467h.InterfaceC9073e;
import sg.bigo.ads.common.utils.AbstractC9129n;
import sg.bigo.ads.common.utils.C9116a;
import sg.bigo.ads.common.utils.C9117b;
import sg.bigo.ads.common.utils.C9119d;
import sg.bigo.ads.common.utils.C9120e;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.utils.C9136u;
import sg.bigo.ads.common.view.AdImageView;
import sg.bigo.ads.common.view.RoundedFrameLayout;
import sg.bigo.ads.core.adview.InterfaceC9241g;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.p447ad.interstitial.AbstractC8967e;
import sg.bigo.ads.p447ad.p448a.C8932a;
import sg.bigo.ads.p447ad.p448a.C8935b;
import sg.bigo.ads.p447ad.p448a.C8937d;

/* renamed from: sg.bigo.ads.ad.interstitial.i */
/* loaded from: classes4.dex */
public final class C8971i<T extends AbstractC8967e> {

    /* renamed from: a */
    final C8971i<T>.c f25615a;

    /* renamed from: b */
    final AbstractC8965c<T> f25616b;

    /* renamed from: c */
    final C8935b f25617c;

    /* renamed from: d */
    final InterfaceC9000j f25618d;

    /* renamed from: e */
    final Context f25619e;

    /* renamed from: f */
    final b f25620f;

    /* renamed from: g */
    FrameLayout f25621g;

    /* renamed from: h */
    TextView f25622h;

    /* renamed from: i */
    RoundedFrameLayout f25623i;

    /* renamed from: j */
    RoundedFrameLayout f25624j;

    /* renamed from: k */
    C8971i<T>.e f25625k;

    /* renamed from: l */
    d f25626l;

    /* renamed from: n */
    final a f25628n;

    /* renamed from: o */
    final a f25629o;

    /* renamed from: q */
    C8968f f25631q;

    /* renamed from: r */
    View f25632r;

    /* renamed from: m */
    boolean f25627m = false;

    /* renamed from: p */
    final List<Object> f25630p = new ArrayList();

    /* renamed from: s */
    private boolean f25633s = false;

    /* renamed from: sg.bigo.ads.ad.interstitial.i$a */
    static class a {

        /* renamed from: a */
        int f25689a;

        /* renamed from: b */
        int f25690b;

        /* renamed from: c */
        long f25691c;

        /* renamed from: d */
        long[] f25692d;

        /* renamed from: e */
        boolean f25693e;

        private a() {
            this.f25689a = 0;
            this.f25690b = 3;
            this.f25691c = -1L;
            this.f25692d = new long[5];
            this.f25693e = false;
        }

        /* synthetic */ a(byte b2) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        final void m29833a(int r8, int r9, boolean r10) {
            /*
                r7 = this;
                if (r8 < 0) goto L40
                long[] r0 = r7.f25692d
                int r1 = r0.length
                if (r8 < r1) goto L8
                goto L40
            L8:
                boolean r1 = r7.f25693e
                if (r1 != 0) goto L10
                r7.f25689a = r8
                r7.f25690b = r9
            L10:
                r2 = 1
                if (r9 != r2) goto L1a
                long r9 = android.os.SystemClock.elapsedRealtime()
                r0[r8] = r9
                return
            L1a:
                r0 = 2
                if (r1 == 0) goto L2d
                long r3 = r7.f25691c
                r5 = -1
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L29
                if (r10 == 0) goto L3a
                if (r9 != r0) goto L3a
            L29:
                r7.f25689a = r8
                r7.f25690b = r9
            L2d:
                long r3 = android.os.SystemClock.elapsedRealtime()
                long[] r10 = r7.f25692d
                r5 = r10[r8]
                long r3 = r3 - r5
                r7.f25691c = r3
                r10[r8] = r3
            L3a:
                if (r9 != r0) goto L3d
                goto L3e
            L3d:
                r2 = 0
            L3e:
                r7.f25693e = r2
            L40:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.p447ad.interstitial.C8971i.a.m29833a(int, int, boolean):void");
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.i$b */
    public interface b {
        /* renamed from: a */
        void mo29751a(C8937d c8937d);
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.i$c */
    class c {

        /* renamed from: a */
        long f25694a;

        /* renamed from: b */
        long f25695b;

        /* renamed from: c */
        long f25696c;

        private c() {
        }

        /* synthetic */ c(C8971i c8971i, byte b2) {
            this();
        }

        /* renamed from: a */
        static void m29834a(String str) {
            C9252a.m31116a(1006, 10205, str);
        }

        /* renamed from: a */
        static void m29835a(C8937d c8937d, int i2) {
            C9252a.m31158a(c8937d == null ? null : c8937d.m29514t(), false, 0, i2, false, -1L, -1, -1, -1L, -1, -1, -1L);
        }

        /* renamed from: a */
        final void m29836a(C8937d c8937d, int i2, boolean z) {
            C9252a.m31158a(c8937d == null ? null : c8937d.m29514t(), false, 2, i2, z, (SystemClock.elapsedRealtime() - this.f25694a) - this.f25696c, C8971i.this.f25628n.f25689a, C8971i.this.f25628n.f25690b, C8971i.this.f25628n.f25691c, C8971i.this.f25629o.f25689a, C8971i.this.f25629o.f25690b, C8971i.this.f25629o.f25691c);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.i$d */
    static class d {

        /* renamed from: a */
        ArgbEvaluator f25698a;

        /* renamed from: b */
        GradientDrawable f25699b;

        /* renamed from: c */
        Integer f25700c;

        /* renamed from: d */
        Integer f25701d;

        private d() {
            this.f25698a = new ArgbEvaluator();
        }

        /* synthetic */ d(byte b2) {
            this();
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.i$e */
    class e {

        /* renamed from: a */
        final AbstractC9129n f25702a;

        e(int i2) {
            final long j2 = i2 * 1000;
            this.f25702a = new AbstractC9129n(j2) { // from class: sg.bigo.ads.ad.interstitial.i.e.1
                @Override // sg.bigo.ads.common.utils.AbstractC9129n
                /* renamed from: a */
                public final void mo29706a() {
                    C8935b c8935b = C8971i.this.f25617c;
                    List<C8937d> m29490s = c8935b.m29490s();
                    C8937d c8937d = (m29490s == null || !m29490s.contains(c8935b.f25240n)) ? null : c8935b.f25240n;
                    if (c8937d != null) {
                        C8971i.this.m29832a(true, C8971i.this.f25623i, c8937d, 1, false, false);
                        return;
                    }
                    C8935b c8935b2 = C8971i.this.f25617c;
                    List<C8937d> m29490s2 = c8935b2.m29490s();
                    C8937d c8937d2 = (m29490s2 == null || !m29490s2.contains(c8935b2.f25241o)) ? null : c8935b2.f25241o;
                    if (c8937d2 != null) {
                        C8971i.this.m29832a(true, C8971i.this.f25624j, c8937d2, 2, false, false);
                    } else {
                        C8971i.this.f25620f.mo29751a(null);
                        c.m29834a("Error finish");
                    }
                }

                @Override // sg.bigo.ads.common.utils.AbstractC9129n
                /* renamed from: a */
                public final void mo29707a(final long j3) {
                    C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.e.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            TextView textView = C8971i.this.f25622h;
                            if (textView != null) {
                                textView.setText(textView.getContext().getString(C8922R.string.bigo_ad_double_video_count_down, Long.valueOf((j3 + 900) / 1000)));
                            }
                            d dVar = C8971i.this.f25626l;
                            if (dVar == null || dVar.f25699b == null) {
                                return;
                            }
                            float f2 = (j3 * 1.0f) / j2;
                            dVar.f25699b.setColors(new int[]{((Integer) dVar.f25698a.evaluate(f2, dVar.f25700c, dVar.f25701d)).intValue(), ((Integer) dVar.f25698a.evaluate(f2, dVar.f25701d, dVar.f25700c)).intValue()});
                        }
                    });
                }
            };
        }
    }

    public C8971i(Context context, C8935b c8935b, AbstractC8965c<T> abstractC8965c, b bVar) {
        byte b2 = 0;
        this.f25615a = new c(this, b2);
        this.f25628n = new a(b2);
        this.f25629o = new a(b2);
        this.f25619e = context;
        this.f25616b = abstractC8965c;
        this.f25617c = c8935b;
        this.f25620f = bVar;
        C8937d c8937d = c8935b.f25240n;
        this.f25618d = c8937d == null ? null : c8937d.m29514t().mo30104c();
    }

    /* renamed from: a */
    private void m29825a(View view, final C8937d c8937d) {
        if (view == null) {
            m29831a(c8937d, true);
            return;
        }
        C8964b.m29795c(view, new C9117b.a() { // from class: sg.bigo.ads.ad.interstitial.i.3
            @Override // sg.bigo.ads.common.utils.C9117b.a, android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                C8971i.this.m29831a(c8937d, false);
                FrameLayout frameLayout = C8971i.this.f25621g;
                if (frameLayout != null) {
                    C8964b.m29788a(frameLayout, 1.0f, 0.0f, new C9117b.a() { // from class: sg.bigo.ads.ad.interstitial.i.3.1
                        @Override // sg.bigo.ads.common.utils.C9117b.a, android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation2) {
                            C8971i.this.m29829a();
                        }
                    });
                }
            }
        });
        RoundedFrameLayout roundedFrameLayout = this.f25623i;
        if (view == roundedFrameLayout) {
            roundedFrameLayout = this.f25624j;
        }
        if (roundedFrameLayout != null) {
            C8964b.m29788a(roundedFrameLayout, 1.0f, 0.0f, null);
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m29826a(C8971i c8971i, final Context context, final AdImageView adImageView, final ImageView imageView, final Bitmap bitmap) {
        C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.2
            @Override // java.lang.Runnable
            public final void run() {
                final Bitmap m30718a = C9119d.m30718a(context, bitmap);
                C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (m30718a != null) {
                            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            imageView.setImageBitmap(m30718a);
                        }
                        adImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        adImageView.setBackground(null);
                        adImageView.setImageBitmap(bitmap);
                    }
                });
            }
        });
    }

    /* renamed from: b */
    private void m29828b() {
        this.f25627m = true;
        this.f25630p.clear();
    }

    /* renamed from: a */
    final void m29829a() {
        C9136u.m30809a(this.f25621g);
        m29828b();
    }

    /* renamed from: a */
    final void m29830a(final Context context, final RoundedFrameLayout roundedFrameLayout, final C8937d c8937d, String str, final a aVar) {
        final InterfaceC9018n t = c8937d.m29514t();
        InterfaceC9018n.a mo30192ac = t.mo30192ac();
        final String mo30226a = mo30192ac == null ? null : mo30192ac.mo30226a();
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.bottomMargin = C9120e.m30723a(context, 32);
        roundedFrameLayout.addView(frameLayout, layoutParams);
        final ImageView imageView = new ImageView(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        final AdImageView adImageView = new AdImageView(context);
        frameLayout.addView(adImageView, new FrameLayout.LayoutParams(-1, -1));
        adImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        adImageView.setBackgroundColor(C9132q.m30791b("#FFE1E1E6", -7829368));
        adImageView.setImageDrawable(C9116a.m30691a(context, C8922R.drawable.bigo_ad_icon_default_only_icon));
        if (TextUtils.isEmpty(str) || !URLUtil.isNetworkUrl(str)) {
            final boolean[] zArr = {false};
            String mo30176aB = t.mo30176aB();
            final String mo30194ae = t.mo30194ae();
            InterfaceC9073e interfaceC9073e = new InterfaceC9073e() { // from class: sg.bigo.ads.ad.interstitial.i.7
                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29500a(int i2, String str2, String str3) {
                    aVar.m29833a(1, 0, true);
                    if (TextUtils.isEmpty(mo30194ae) || !URLUtil.isNetworkUrl(mo30194ae)) {
                        return;
                    }
                    InterfaceC9073e interfaceC9073e2 = new InterfaceC9073e() { // from class: sg.bigo.ads.ad.interstitial.i.7.1
                        @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                        /* renamed from: a */
                        public final void mo29500a(int i3, String str4, String str5) {
                            aVar.m29833a(3, 0, true);
                        }

                        @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                        /* renamed from: a */
                        public final void mo29501a(Bitmap bitmap, C9072d c9072d) {
                            aVar.m29833a(3, 2, true);
                            zArr[0] = true;
                            C8971i.m29826a(C8971i.this, context, adImageView, imageView, bitmap);
                        }
                    };
                    C8971i.this.f25630p.add(interfaceC9073e2);
                    aVar.m29833a(3, 1, true);
                    C9071c.m30485a(mo30194ae, t.mo30100aa(), interfaceC9073e2);
                }

                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29501a(Bitmap bitmap, C9072d c9072d) {
                    aVar.m29833a(1, 2, true);
                    zArr[0] = true;
                    C8971i.m29826a(C8971i.this, context, adImageView, imageView, bitmap);
                }
            };
            aVar.m29833a(1, 1, true);
            if (TextUtils.isEmpty(mo30176aB) || !URLUtil.isNetworkUrl(mo30176aB)) {
                interfaceC9073e.mo29500a(0, "", "");
            } else {
                this.f25630p.add(interfaceC9073e);
                C9071c.m30485a(mo30176aB, t.mo30100aa(), interfaceC9073e);
            }
            String m30517b = (TextUtils.isEmpty(mo30226a) || !URLUtil.isNetworkUrl(mo30226a)) ? C9077j.m30517b(t.mo30210au()) : mo30226a;
            final String str2 = m30517b;
            String str3 = m30517b;
            InterfaceC9073e interfaceC9073e2 = new InterfaceC9073e() { // from class: sg.bigo.ads.ad.interstitial.i.8
                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29500a(int i2, String str4, String str5) {
                    aVar.m29833a(TextUtils.equals(str2, mo30226a) ? 2 : 4, 0, false);
                }

                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29501a(Bitmap bitmap, C9072d c9072d) {
                    aVar.m29833a(TextUtils.equals(str2, mo30226a) ? 2 : 4, 2, false);
                    if (zArr[0]) {
                        return;
                    }
                    C8971i.m29826a(C8971i.this, context, adImageView, imageView, bitmap);
                }
            };
            if (!TextUtils.isEmpty(str3) && URLUtil.isNetworkUrl(str3)) {
                aVar.m29833a(TextUtils.equals(str3, mo30226a) ? 2 : 4, 1, false);
                this.f25630p.add(interfaceC9073e2);
                C9071c.m30485a(str3, t.mo30100aa(), interfaceC9073e2);
            }
        } else {
            int i2 = TextUtils.equals(str, t.mo30176aB()) ? 1 : TextUtils.equals(str, t.mo30194ae()) ? 3 : 0;
            aVar.m29833a(i2, 1, true);
            final int i3 = i2;
            InterfaceC9073e interfaceC9073e3 = new InterfaceC9073e() { // from class: sg.bigo.ads.ad.interstitial.i.6
                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29500a(int i4, String str4, String str5) {
                    aVar.m29833a(i3, 0, true);
                }

                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29501a(Bitmap bitmap, C9072d c9072d) {
                    C8971i.m29826a(C8971i.this, context, adImageView, imageView, bitmap);
                    aVar.m29833a(i3, 2, true);
                }
            };
            this.f25630p.add(interfaceC9073e3);
            C9071c.m30485a(str, t.mo30100aa(), interfaceC9073e3);
        }
        RoundedFrameLayout roundedFrameLayout2 = new RoundedFrameLayout(context);
        roundedFrameLayout2.setCornerRadius(C9120e.m30723a(context, 6));
        roundedFrameLayout.addView(roundedFrameLayout2, new FrameLayout.LayoutParams(-1, C9120e.m30723a(context, 44), 80));
        View view = new View(context);
        view.setBackgroundColor(-1);
        roundedFrameLayout2.addView(view, new FrameLayout.LayoutParams(-1, -1));
        final ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(mo30226a) && URLUtil.isNetworkUrl(mo30226a)) {
            arrayList.add(mo30226a);
        }
        String mo30176aB2 = t.mo30176aB();
        if (!TextUtils.isEmpty(mo30176aB2) && URLUtil.isNetworkUrl(mo30176aB2)) {
            arrayList.add(mo30176aB2);
        }
        String mo30194ae2 = t.mo30194ae();
        if (!TextUtils.isEmpty(mo30194ae2) && URLUtil.isNetworkUrl(mo30194ae2)) {
            arrayList.add(mo30194ae2);
        }
        String m30517b2 = C9077j.m30517b(t.mo30210au());
        if (!TextUtils.isEmpty(m30517b2)) {
            arrayList.add(m30517b2);
        }
        if (arrayList.size() > 0) {
            String str4 = (String) arrayList.remove(0);
            final RoundedFrameLayout roundedFrameLayout3 = new RoundedFrameLayout(context);
            roundedFrameLayout3.setCornerRadius(C9120e.m30723a(context, 4));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C9120e.m30723a(context, 44), C9120e.m30723a(context, 44), 83);
            layoutParams2.leftMargin = C9120e.m30723a(context, 12);
            layoutParams2.bottomMargin = C9120e.m30723a(context, 10);
            roundedFrameLayout.addView(roundedFrameLayout3, layoutParams2);
            final AdImageView adImageView2 = new AdImageView(context);
            roundedFrameLayout3.addView(adImageView2, new FrameLayout.LayoutParams(C9120e.m30723a(context, 44), C9120e.m30723a(context, 44), 17));
            InterfaceC9073e interfaceC9073e4 = new InterfaceC9073e() { // from class: sg.bigo.ads.ad.interstitial.i.9
                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29500a(int i4, String str5, String str6) {
                    if (C8971i.this.f25627m) {
                        return;
                    }
                    C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.9.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (C8971i.this.f25627m || arrayList.size() <= 0) {
                                return;
                            }
                            adImageView2.m30815a((String) arrayList.remove(0), t.mo30100aa());
                        }
                    });
                }

                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29501a(Bitmap bitmap, C9072d c9072d) {
                    if (C8971i.this.f25627m) {
                        return;
                    }
                    roundedFrameLayout3.setShadowColor(C9132q.m30791b("#50000000", -1));
                    roundedFrameLayout3.setShadowRadius(C9120e.m30723a(context, 4));
                }
            };
            this.f25630p.add(interfaceC9073e4);
            adImageView2.m30816a(interfaceC9073e4);
            adImageView2.m30815a(str4, t.mo30100aa());
        }
        TextView textView = new TextView(context);
        textView.setTextColor(C9132q.m30791b("#333333", ViewCompat.MEASURED_STATE_MASK));
        textView.setTextSize(16.0f);
        textView.setSingleLine(true);
        textView.setGravity(16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, C9120e.m30723a(context, 44), 83);
        layoutParams3.leftMargin = C9120e.m30723a(context, 65);
        layoutParams3.rightMargin = C9120e.m30723a(context, 52);
        roundedFrameLayout.addView(textView, layoutParams3);
        String title = c8937d.getTitle();
        if (TextUtils.isEmpty(title)) {
            title = c8937d.getDescription();
        }
        textView.setText(title);
        RoundedFrameLayout roundedFrameLayout4 = new RoundedFrameLayout(context);
        roundedFrameLayout4.setCornerRadius(C9120e.m30723a(context, 14));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(C9120e.m30723a(context, 28), C9120e.m30723a(context, 28), 85);
        layoutParams4.rightMargin = C9120e.m30723a(context, 12);
        layoutParams4.bottomMargin = C9120e.m30723a(context, 8);
        roundedFrameLayout.addView(roundedFrameLayout4, layoutParams4);
        View view2 = new View(context);
        roundedFrameLayout4.addView(view2, new FrameLayout.LayoutParams(-1, -1));
        Integer z = c8937d.m29536z();
        if (z == null) {
            z = Integer.valueOf(C9132q.m30791b("#01B5FF", -16776961));
        }
        view2.setBackgroundColor(z.intValue());
        ImageView imageView2 = new ImageView(context);
        roundedFrameLayout4.addView(imageView2, new FrameLayout.LayoutParams(-1, -1));
        imageView2.setImageDrawable(C9116a.m30691a(context, C8922R.drawable.bigo_ic_double_video_small_play));
        FrameLayout frameLayout2 = this.f25621g;
        InterfaceC9000j interfaceC9000j = this.f25618d;
        if (frameLayout2 != null) {
            C8932a.m29477a(frameLayout2, roundedFrameLayout, 8, new InterfaceC9241g() { // from class: sg.bigo.ads.ad.interstitial.i.10
                @Override // sg.bigo.ads.core.adview.InterfaceC9241g
                /* renamed from: a */
                public final void mo29507a(int i4, int i5, int i6, int i7) {
                    C8971i.this.m29832a(true, roundedFrameLayout, c8937d, c8937d == C8971i.this.f25617c.f25240n ? 1 : c8937d == C8971i.this.f25617c.f25241o ? 2 : 0, true, false);
                }
            }, interfaceC9000j == null ? 0 : interfaceC9000j.mo30028a("multi_ads.click_type"));
        }
        ImageView imageView3 = new ImageView(context);
        frameLayout.addView(imageView3, new FrameLayout.LayoutParams(C9120e.m30723a(context, 60), C9120e.m30723a(context, 60), 17));
        imageView3.setImageDrawable(C9116a.m30691a(context, C8922R.drawable.bigo_ic_double_video_play));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout.addView(frameLayout3, new FrameLayout.LayoutParams(C9120e.m30723a(context, Opcodes.IF_ICMPNE), C9120e.m30723a(context, Opcodes.IF_ICMPNE), 17));
        final ImageView imageView4 = new ImageView(context);
        frameLayout3.addView(imageView4, new FrameLayout.LayoutParams(C9120e.m30723a(context, 100), C9120e.m30723a(context, 100), 85));
        imageView4.setImageDrawable(C9116a.m30691a(context, C8922R.drawable.bigo_ad_click_guide));
        final ImageView imageView5 = new ImageView(context);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(C9120e.m30723a(context, 10), C9120e.m30723a(context, 10), 85);
        layoutParams5.rightMargin = C9120e.m30723a(context, 64);
        layoutParams5.bottomMargin = C9120e.m30723a(context, 64);
        frameLayout3.addView(imageView5, layoutParams5);
        imageView5.setImageDrawable(C9116a.m30691a(context, C8922R.drawable.bigo_ad_click_ripple));
        int mo30028a = interfaceC9000j.mo30028a("multi_ads.guided_click_gesture_show_time");
        int i4 = (mo30028a == 2 || mo30028a == 3) ? ((mo30028a * 2) - 1) * 1000 : 0;
        imageView4.setVisibility(8);
        imageView5.setVisibility(8);
        frameLayout3.postDelayed(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.i.11
            @Override // java.lang.Runnable
            public final void run() {
                if (C8971i.this.f25627m) {
                    return;
                }
                imageView4.setVisibility(0);
                imageView5.setVisibility(0);
                C8964b.m29788a(imageView4, 0.0f, 1.0f, new C9117b.a() { // from class: sg.bigo.ads.ad.interstitial.i.11.1
                    @Override // sg.bigo.ads.common.utils.C9117b.a, android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        C8964b.m29790a(imageView4, imageView5, 0);
                    }
                });
            }
        }, i4);
    }

    /* renamed from: a */
    final void m29831a(C8937d c8937d, boolean z) {
        if (z) {
            m29829a();
        }
        this.f25620f.mo29751a(c8937d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m29832a(boolean z, View view, C8937d c8937d, int i2, boolean z2, boolean z3) {
        if (this.f25633s) {
            return;
        }
        this.f25633s = true;
        if (z3) {
            c.m29835a(c8937d, i2);
        } else {
            this.f25615a.m29836a(c8937d, i2, z2);
        }
        if (z) {
            m29825a(view, c8937d);
        } else {
            m29831a(c8937d, true);
        }
    }
}
