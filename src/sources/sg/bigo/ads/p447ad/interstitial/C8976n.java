package sg.bigo.ads.p447ad.interstitial;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import sg.bigo.ads.C8922R;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.common.C9077j;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p467h.C9071c;
import sg.bigo.ads.common.p467h.C9072d;
import sg.bigo.ads.common.p467h.InterfaceC9073e;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9116a;
import sg.bigo.ads.common.utils.C9119d;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.utils.C9136u;
import sg.bigo.ads.p447ad.p448a.C8936c;
import sg.bigo.ads.p447ad.p448a.C8939f;

/* renamed from: sg.bigo.ads.ad.interstitial.n */
/* loaded from: classes4.dex */
public final class C8976n {

    /* renamed from: a */
    Bitmap f25874a;

    /* renamed from: b */
    private final C8936c f25875b;

    /* renamed from: c */
    private int f25876c = 0;

    /* renamed from: d */
    private final List<a> f25877d = new ArrayList();

    /* renamed from: sg.bigo.ads.ad.interstitial.n$a */
    interface a {
        /* renamed from: a */
        void mo29905a();
    }

    public C8976n(C8936c c8936c) {
        this.f25875b = c8936c;
    }

    /* renamed from: a */
    private void m29898a(final ImageView imageView) {
        m29901a(new a() { // from class: sg.bigo.ads.ad.interstitial.n.4
            @Override // sg.bigo.ads.p447ad.interstitial.C8976n.a
            /* renamed from: a */
            public final void mo29905a() {
                C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.n.4.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        imageView.setImageBitmap(C8976n.this.f25874a);
                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    }
                });
            }
        });
    }

    /* renamed from: a */
    private static void m29899a(TextView textView, String str) {
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
        }
    }

    /* renamed from: a */
    private static void m29900a(TextView textView, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        } else {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            textView.setText(str2);
        }
    }

    /* renamed from: a */
    private synchronized void m29901a(a aVar) {
        if (this.f25874a != null) {
            aVar.mo29905a();
            return;
        }
        this.f25877d.add(aVar);
        if (this.f25876c == 1) {
            return;
        }
        this.f25876c = 1;
        InterfaceC9018n m29514t = this.f25875b.m29514t();
        if (!m29514t.mo30175aA()) {
            String mo30176aB = m29514t.mo30176aB();
            if (C9132q.m30789a((CharSequence) mo30176aB)) {
                return;
            }
            C9071c.m30485a(mo30176aB, m29514t.mo30100aa(), new InterfaceC9073e() { // from class: sg.bigo.ads.ad.interstitial.n.3
                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29500a(int i2, String str, String str2) {
                    C8976n.this.m29902a((Bitmap) null);
                }

                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29501a(Bitmap bitmap, C9072d c9072d) {
                    C8976n.this.m29902a(bitmap);
                }
            });
            return;
        }
        String m30517b = C9077j.m30517b(m29514t.mo30210au());
        if (C9132q.m30789a((CharSequence) m30517b)) {
            return;
        }
        final String path = Uri.parse(m30517b).getPath();
        C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.ad.interstitial.n.2
            @Override // java.lang.Runnable
            public final void run() {
                C8976n.this.m29902a(C9119d.m30720a(Uri.parse(path).getPath()));
            }
        });
    }

    /* renamed from: a */
    final synchronized void m29902a(Bitmap bitmap) {
        this.f25874a = bitmap;
        Iterator<a> it = this.f25877d.iterator();
        while (it.hasNext()) {
            it.next().mo29905a();
            it.remove();
        }
        this.f25876c = 2;
    }

    /* renamed from: a */
    public final void m29903a(final ViewGroup viewGroup) {
        m29901a(new a() { // from class: sg.bigo.ads.ad.interstitial.n.5
            @Override // sg.bigo.ads.p447ad.interstitial.C8976n.a
            /* renamed from: a */
            public final void mo29905a() {
                C9060c.m30445b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.n.5.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context = viewGroup.getContext();
                        if (context != null) {
                            ImageView imageView = new ImageView(context);
                            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                            imageView.setImageBitmap(C9119d.m30718a(context, C8976n.this.f25874a));
                            C9136u.m30810a(imageView, viewGroup, null, 0);
                        }
                    }
                });
            }
        });
    }

    /* renamed from: a */
    public final void m29904a(ViewGroup viewGroup, View view, int i2, int i3, int i4, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        InterfaceC9007c.d popPage = this.f25875b.getPopPage();
        TextView textView = (TextView) view.findViewById(C8922R.id.inter_title);
        if (textView != null) {
            textView.setTag(2);
            m29900a(textView, this.f25875b.getTitle(), popPage == null ? "" : popPage.mo30146b());
            arrayList.add(textView);
        }
        TextView textView2 = (TextView) view.findViewById(C8922R.id.inter_description);
        if (textView2 != null) {
            textView2.setTag(6);
            m29900a(textView2, this.f25875b.getDescription(), popPage == null ? "" : popPage.mo30147c());
            arrayList.add(textView2);
        }
        TextView textView3 = (TextView) view.findViewById(C8922R.id.inter_warning);
        if (textView3 != null) {
            textView3.setTag(8);
            m29899a(textView3, this.f25875b.getWarning());
            arrayList.add(textView3);
        }
        TextView textView4 = (TextView) view.findViewById(C8922R.id.inter_btn_cta);
        if (textView4 != null) {
            textView4.setTag(7);
            m29900a(textView4, this.f25875b.getCallToAction(), "");
            arrayList.add(textView4);
        }
        TextView textView5 = (TextView) view.findViewById(C8922R.id.inter_btn_cta_main);
        if (textView5 != null) {
            textView5.setTag(7);
            m29900a(textView5, this.f25875b.getCallToAction(), "");
            arrayList.add(textView5);
        }
        ImageView imageView = (ImageView) view.findViewById(C8922R.id.end_page_image);
        if (imageView != null) {
            imageView.setTag(5);
            Bitmap bitmap = this.f25874a;
            if (bitmap == null && this.f25875b.m29514t().mo30187aM() != null) {
                bitmap = (Bitmap) this.f25875b.m29514t().mo30187aM().first;
                C9080a.m30531a(0, 3, "InterstitialNativeRenderer", "video is not ready, endpage show image for backup.");
            }
            imageView.setImageBitmap(bitmap);
        }
        TextView textView6 = (TextView) view.findViewById(C8922R.id.inter_company);
        if (textView6 != null) {
            textView6.setTag(26);
            if (popPage == null || C9132q.m30789a((CharSequence) popPage.mo30150f())) {
                textView6.setVisibility(8);
            } else {
                m29900a(textView6, popPage.mo30150f(), "");
            }
            arrayList.add(textView6);
        }
        TextView textView7 = (TextView) view.findViewById(C8922R.id.star_num);
        View findViewById = view.findViewById(C8922R.id.star_layout);
        if (textView7 != null && findViewById != null) {
            findViewById.setTag(26);
            textView7.setText(C8939f.m29540c(this.f25875b.m29514t().mo30113k()));
            arrayList.add(findViewById);
        }
        TextView textView8 = (TextView) view.findViewById(C8922R.id.commit_num);
        if (textView8 != null) {
            textView8.setTag(26);
            textView8.setText(C8939f.m29539b(this.f25875b.m29514t().mo30113k()) + " " + C9116a.m30693a(viewGroup.getContext(), C8922R.string.bigo_ad_comment_num_text, new Object[0]));
            arrayList.add(textView8);
        }
        TextView textView9 = (TextView) view.findViewById(C8922R.id.download_num);
        View findViewById2 = view.findViewById(C8922R.id.download_num_layout);
        if (textView9 != null && findViewById2 != null) {
            findViewById2.setTag(26);
            textView9.setText(C8939f.m29538a(this.f25875b.m29514t().mo30113k()));
            arrayList.add(findViewById2);
        }
        View findViewById3 = view.findViewById(C8922R.id.everyone_layout);
        if (findViewById3 != null) {
            findViewById3.setTag(26);
            arrayList.add(findViewById3);
        }
        final ImageView imageView2 = (ImageView) view.findViewById(C8922R.id.inter_icon);
        AdOptionsView adOptionsView = (AdOptionsView) view.findViewById(C8922R.id.inter_options);
        MediaView mediaView = (MediaView) view.findViewById(C8922R.id.inter_media);
        this.f25875b.f25280u = i4;
        this.f25875b.mo29509a(viewGroup, mediaView, imageView2, adOptionsView, (List<View>) arrayList, i3, viewArr);
        if (imageView2 == null || this.f25875b.hasIcon()) {
            return;
        }
        String mo30145a = popPage != null ? popPage.mo30145a() : "";
        if (!C9132q.m30789a((CharSequence) mo30145a) && URLUtil.isNetworkUrl(mo30145a)) {
            C9071c.m30485a(mo30145a, this.f25875b.m29514t().mo30100aa(), new InterfaceC9073e() { // from class: sg.bigo.ads.ad.interstitial.n.1
                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29500a(int i5, String str, String str2) {
                }

                @Override // sg.bigo.ads.common.p467h.InterfaceC9073e
                /* renamed from: a */
                public final void mo29501a(Bitmap bitmap2, C9072d c9072d) {
                    imageView2.setImageBitmap(bitmap2);
                }
            });
        } else if (i2 == 2) {
            imageView2.setImageDrawable(C9116a.m30691a(imageView2.getContext(), C8922R.drawable.bigo_ad_icon_default));
        } else if (i2 == 1) {
            m29898a(imageView2);
        }
    }
}
