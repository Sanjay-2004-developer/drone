package sg.bigo.ads.ad.a;

import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.File;
import java.net.URI;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import sg.bigo.ads.ad.b;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.api.core.n;
import sg.bigo.ads.common.m.c;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.core.c.b;
import sg.bigo.ads.core.f.a.a;
import sg.bigo.ads.core.f.a.j;
import sg.bigo.ads.core.f.a.k;
import sg.bigo.ads.core.f.a.n;
import sg.bigo.ads.core.f.a.p;
import sg.bigo.ads.core.player.a;

/* loaded from: classes4.dex */
public class d extends c {

    /* renamed from: n, reason: collision with root package name */
    private a.InterfaceC0374a f17588n;

    /* renamed from: o, reason: collision with root package name */
    private Pair<Boolean, Boolean> f17589o;
    public sg.bigo.ads.core.player.c v;
    public p w;

    public d(g gVar) {
        super(gVar);
    }

    static /* synthetic */ int a(d dVar, String str) {
        if (q.a((CharSequence) str)) {
            return 10074;
        }
        int f2 = dVar.f17602b.f18299b.f();
        sg.bigo.ads.api.a.e eVar = sg.bigo.ads.api.a.f.f18255a;
        k kVar = new k(f2, (eVar == null || eVar.m() == null) ? 0 : eVar.m().a());
        p a2 = kVar.a(str);
        int i2 = kVar.f19654a;
        String str2 = kVar.f19656c;
        long j2 = kVar.f19655b;
        if (a2 != null && a2.f19688n != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(a2.f19688n.f19631c.hashCode());
            a2.f19689o = sb.toString();
            dVar.v = new sg.bigo.ads.core.player.c(a2, dVar.f17604d);
            dVar.f17576q.a(a2);
            dVar.w = a2;
            dVar.y();
            sg.bigo.ads.core.d.a.a(dVar.f17576q, i2, j2);
            return 0;
        }
        sg.bigo.ads.core.f.a.e eVar2 = kVar.f19657d;
        List<n> list = kVar.f19658e;
        if (eVar2 == null) {
            return 10075;
        }
        int i3 = eVar2.f19638a;
        if (i3 == 10062) {
            sg.bigo.ads.core.f.a.f fVar = sg.bigo.ads.core.f.a.f.NO_ADS_VAST_RESPONSE;
        } else if (i3 == 10073) {
            sg.bigo.ads.core.f.a.f fVar2 = sg.bigo.ads.core.f.a.f.WRAPPER_TIMEOUT;
        } else {
            sg.bigo.ads.core.f.a.f fVar3 = sg.bigo.ads.core.f.a.f.XML_PARSING_ERROR;
        }
        sg.bigo.ads.core.player.c.a(list);
        sg.bigo.ads.core.d.a.a(dVar.f17576q, i2, str2, j2, i3, eVar2.f19639b);
        return i3;
    }

    static /* synthetic */ void a(d dVar, String str, int[] iArr) {
        VideoController videoController;
        VideoController.VideoLifeCallback videoLifeCallback;
        VideoController.b bVar;
        VideoController.c cVar;
        videoController = dVar.getVideoController();
        if (videoController != null) {
            videoLifeCallback = videoController.getVideoLifeCallback();
            bVar = videoController.getLoadHTMLCallback();
            cVar = videoController.getProgressChangeListener();
        } else {
            videoLifeCallback = null;
            bVar = null;
            cVar = null;
        }
        str.hashCode();
        switch (str) {
            case "AdClosed":
                sg.bigo.ads.core.player.c cVar2 = dVar.v;
                if (cVar2 != null) {
                    cVar2.a(cVar2.f20015a.f19679e, "va_close");
                    break;
                }
                break;
            case "AdLoaded":
                sg.bigo.ads.core.player.c cVar3 = dVar.v;
                if (cVar3 != null) {
                    cVar3.f20017c = true;
                    break;
                }
                break;
            case "AdVideoBuffered":
                if (videoLifeCallback instanceof VideoController.a) {
                    ((VideoController.a) videoLifeCallback).b();
                    break;
                }
                break;
            case "AdBackupImgTimeout":
                sg.bigo.ads.core.d.a.a(dVar.f17602b.f18298a, new AdError(2006, "video is not ready in 5s when fix time strategy"), dVar.i());
                if (bVar != null) {
                    bVar.b();
                    break;
                }
                break;
            case "AdVideoComplete":
                if (videoLifeCallback != null) {
                    videoLifeCallback.onVideoEnd();
                }
                sg.bigo.ads.core.player.c cVar4 = dVar.v;
                if (cVar4 != null) {
                    sg.bigo.ads.api.core.n nVar = dVar.f17576q;
                    cVar4.a(cVar4.f20015a.f19678d, "va_comp");
                    cVar4.a(cVar4.f20015a.f19676b, "va_prog1");
                    cVar4.a(cVar4.f20015a.f19677c, "va_prog2");
                    if (!cVar4.f20021g) {
                        cVar4.f20021g = true;
                        sg.bigo.ads.core.player.c.a(nVar, 6);
                        if (cVar4.f20019e != null) {
                            cVar4.f20019e.a(b.EnumC0362b.f19462d);
                        }
                    }
                }
                if (sg.bigo.ads.api.core.b.e(dVar.f17576q.u()) && dVar.f17602b.f18299b.g() && videoController != null) {
                    videoController.play();
                    break;
                }
                break;
            case "AdVolumeChange":
                if (iArr != null && iArr.length > 0) {
                    int i2 = iArr[0];
                    if (videoLifeCallback != null) {
                        videoLifeCallback.onMuteChange(i2 == 0);
                    }
                    sg.bigo.ads.core.player.c cVar5 = dVar.v;
                    if (cVar5 != null) {
                        sg.bigo.ads.core.player.c.a(dVar.f17576q, i2 != 0 ? 17 : 7);
                        if (cVar5.f20015a != null) {
                            Iterator<j> it = cVar5.f20015a.f19681g.iterator();
                            while (it.hasNext()) {
                                j next = it.next();
                                if ((i2 == 0 && next.f19652a) || (i2 == 100 && !next.f19652a)) {
                                    cVar5.a(next, "va_mst");
                                    it.remove();
                                }
                            }
                        }
                        cVar5.f20020f = i2 / 100 == 0;
                        if (cVar5.f20019e != null) {
                            sg.bigo.ads.core.c.b bVar2 = cVar5.f20019e;
                            float f2 = i2 / 100.0f;
                            if (bVar2.f19447a != null && bVar2.f19448b) {
                                com.iab.omid.library.bigosg.b.a.b bVar3 = bVar2.f19447a;
                                com.iab.omid.library.bigosg.b.a.b.a(f2);
                                com.iab.omid.library.bigosg.e.d.b(bVar3.f8179a);
                                JSONObject jSONObject = new JSONObject();
                                com.iab.omid.library.bigosg.e.b.a(jSONObject, "mediaPlayerVolume", Float.valueOf(f2));
                                com.iab.omid.library.bigosg.e.b.a(jSONObject, "deviceVolume", Float.valueOf(com.iab.omid.library.bigosg.c.f.a().f8279a));
                                bVar3.f8179a.f8243c.a("volumeChange", jSONObject);
                                bVar2.a("video volume change: ".concat(String.valueOf(f2)));
                                break;
                            }
                        }
                    }
                }
                break;
            case "AdSkipped":
                sg.bigo.ads.core.player.c cVar6 = dVar.v;
                if (cVar6 != null) {
                    cVar6.a(cVar6.f20015a.f19680f, "va_skip");
                    if (cVar6.f20019e != null) {
                        cVar6.f20019e.b(b.a.f19457e);
                        break;
                    }
                }
                break;
            case "AdError":
            case "AdVideoTooLate":
                sg.bigo.ads.core.player.c cVar7 = dVar.v;
                if (cVar7 != null) {
                    sg.bigo.ads.api.core.n nVar2 = dVar.f17576q;
                    cVar7.a(sg.bigo.ads.core.f.a.f.GENERAL_LINEAR_AD_ERROR.f19647g, cVar7.f20015a.f19685k);
                    sg.bigo.ads.core.player.c.a(nVar2, 16);
                    if (iArr != null) {
                        dVar.a(2002, "Video error: " + iArr[0]);
                        break;
                    }
                }
                break;
            case "AdVideoPaused":
                if (videoLifeCallback != null) {
                    videoLifeCallback.onVideoPause();
                }
                sg.bigo.ads.core.player.c cVar8 = dVar.v;
                if (cVar8 != null) {
                    cVar8.f20018d = true;
                    Iterator<n> it2 = cVar8.f20015a.f19682h.iterator();
                    while (it2.hasNext()) {
                        cVar8.a(it2.next(), "va_pau");
                    }
                    if (cVar8.f20019e != null) {
                        cVar8.f20019e.b(b.a.f19453a);
                        break;
                    }
                }
                break;
            case "AdVideoStart":
                if (videoLifeCallback != null) {
                    videoLifeCallback.onVideoStart();
                }
                sg.bigo.ads.core.player.c cVar9 = dVar.v;
                break;
            case "AdVideoBuffering":
                if (videoLifeCallback instanceof VideoController.a) {
                    ((VideoController.a) videoLifeCallback).a();
                    break;
                }
                break;
            case "AdLoadHTMLforEndpage":
                if (bVar != null) {
                    bVar.a();
                    break;
                }
                break;
            case "AdVideoPlaying":
                if (videoLifeCallback != null) {
                    videoLifeCallback.onVideoPlay();
                }
                sg.bigo.ads.core.player.c cVar10 = dVar.v;
                if (cVar10 != null && cVar10.f20018d) {
                    cVar10.f20018d = false;
                    Iterator<n> it3 = cVar10.f20015a.f19683i.iterator();
                    while (it3.hasNext()) {
                        cVar10.a(it3.next(), "va_res");
                    }
                    if (cVar10.f20019e != null) {
                        cVar10.f20019e.b(b.a.f19454b);
                        break;
                    }
                }
                break;
            case "AdRemainingTimeChange":
                if (iArr != null && iArr.length > 2) {
                    sg.bigo.ads.core.player.c cVar11 = dVar.v;
                    if (cVar11 != null) {
                        cVar11.a(iArr, dVar.f17576q);
                    }
                    if (cVar != null) {
                        cVar.a(iArr[0], iArr[1]);
                        break;
                    }
                }
                break;
        }
    }

    static /* synthetic */ boolean a(d dVar, int i2) {
        return dVar.f17576q.u() != 4 || i2 >= 5;
    }

    static /* synthetic */ void b(d dVar) {
        VideoController videoController = dVar.getVideoController();
        if (videoController != null) {
            videoController.notifyResourceReady();
        }
    }

    static /* synthetic */ void b(d dVar, int i2) {
        dVar.f17576q.f(i2 != 0 ? i2 != 1 ? i2 != 2 ? 0 : 3 : 4 : 1);
    }

    @Override // sg.bigo.ads.ad.a.c
    public final void a(ViewGroup viewGroup, MediaView mediaView, ImageView imageView, AdOptionsView adOptionsView, List<View> list, int i2, View... viewArr) {
        super.a(viewGroup, mediaView, imageView, adOptionsView, list, i2, viewArr);
        sg.bigo.ads.core.player.c cVar = this.v;
        if (cVar != null) {
            cVar.f20019e = this.f17577r;
        }
    }

    @Override // sg.bigo.ads.ad.a.c
    public void a(final b.a<NativeAd> aVar, int i2) {
        final sg.bigo.ads.api.core.c cVar = this.f17602b.f18298a;
        if (!(cVar instanceof sg.bigo.ads.api.core.n)) {
            aVar.a(this, 1006, IronSourceConstants.RV_CAP_PLACEMENT, "NativeVideo with invalid AdData class type.");
            return;
        }
        n.c ad = ((sg.bigo.ads.api.core.n) cVar).ad();
        if (ad == null) {
            aVar.a(this, 1006, IronSourceConstants.RV_CAP_SESSION, "Missing media video.");
        } else {
            final String a2 = ad.a();
            sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.ad.a.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    int a3 = d.a(d.this, a2);
                    if (a3 != 0) {
                        aVar.a(d.this, 1006, a3, "Invalid media video.");
                        return;
                    }
                    if (!d.a(d.this, (int) ((d.this.w != null ? d.this.w.f19693s : 0L) / 1000))) {
                        aVar.a(d.this, 1006, 1402, "Invalid video duration.");
                        return;
                    }
                    d.this.f17588n = new a.InterfaceC0374a() { // from class: sg.bigo.ads.ad.a.d.1.1
                        @Override // sg.bigo.ads.core.player.a.InterfaceC0374a
                        public final void a(int i3) {
                            d dVar = d.this;
                            sg.bigo.ads.api.core.n nVar = d.this.f17576q;
                            if (!dVar.x && !dVar.y && nVar != null && nVar.aA()) {
                                dVar.y = true;
                                sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.ad.a.e.1

                                    /* renamed from: a */
                                    final /* synthetic */ sg.bigo.ads.api.core.n f17597a;

                                    AnonymousClass1(sg.bigo.ads.api.core.n nVar2) {
                                        r2 = nVar2;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c.C0350c c0350c;
                                        try {
                                            String b2 = sg.bigo.ads.common.j.b(r2.au());
                                            if (TextUtils.isEmpty(b2)) {
                                                return;
                                            }
                                            File file = new File(URI.create(b2));
                                            if (!file.exists() || file.length() <= 0 || (c0350c = sg.bigo.ads.common.m.c.a(BitmapFactory.decodeFile(file.getAbsolutePath())).a().f18676a) == null) {
                                                return;
                                            }
                                            e.this.f17596n = Integer.valueOf(c0350c.f18687a);
                                        } catch (Throwable unused) {
                                        }
                                    }
                                });
                            }
                            d.this.a("is_cache", Boolean.valueOf(i3 == 0));
                            d.this.f17576q.aJ();
                            d.b(d.this);
                            if (d.this.f17606f || d.this.f17607g) {
                                return;
                            }
                            d.b(d.this, i3);
                            aVar.a(d.this);
                        }

                        @Override // sg.bigo.ads.core.player.a.InterfaceC0374a
                        public final void a(String str, sg.bigo.ads.common.d.a aVar2, long j2, boolean z) {
                            if (d.this.f17606f || d.this.f17607g) {
                                return;
                            }
                            d.this.f17576q.f(2);
                            if (cVar.u() != 1) {
                                aVar.a(d.this, 1006, 10202, "video download failed and no backup creative resource.", z);
                                return;
                            }
                            if (((Boolean) d.this.y().first).booleanValue() || d.this.x()) {
                                aVar.a(d.this);
                            } else if (z) {
                                if (aVar2 != null) {
                                    sg.bigo.ads.core.d.a.a(d.this.f17576q, aVar2.f18398b, str, j2, aVar2.f18402f / 1024, 2, "video", aVar2.f18410n);
                                }
                                aVar.a(d.this, 1006, 10202, "video download failed and no backup creative resource.");
                            }
                        }

                        @Override // sg.bigo.ads.core.player.a.InterfaceC0374a
                        public final void b(int i3) {
                            sg.bigo.ads.api.core.n nVar;
                            int i4;
                            if (d.this.f17606f || d.this.f17607g) {
                                return;
                            }
                            if (d.this.f17576q.av()) {
                                nVar = d.this.f17576q;
                                i4 = 3;
                            } else {
                                nVar = d.this.f17576q;
                                i4 = 4;
                            }
                            nVar.f(i4);
                            aVar.a(d.this, 1006, i3, "Failed to download media video.");
                        }
                    };
                    final sg.bigo.ads.core.player.a a4 = sg.bigo.ads.core.player.a.a();
                    final sg.bigo.ads.api.core.n nVar = d.this.f17576q;
                    final a.InterfaceC0374a interfaceC0374a = d.this.f17588n;
                    if (!a4.f19903b.get()) {
                        sg.bigo.ads.common.d.b.a("please execute initAdResource first", (sg.bigo.ads.common.d.a) null);
                    } else if (sg.bigo.ads.common.f.c.a()) {
                        a4.a(nVar, interfaceC0374a);
                    } else {
                        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.player.a.1

                            /* renamed from: a */
                            final /* synthetic */ sg.bigo.ads.api.core.n f19910a;

                            /* renamed from: b */
                            final /* synthetic */ InterfaceC0374a f19911b;

                            public AnonymousClass1(final sg.bigo.ads.api.core.n nVar2, final InterfaceC0374a interfaceC0374a2) {
                                r2 = nVar2;
                                r3 = interfaceC0374a2;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                a.this.a(r2, r3);
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // sg.bigo.ads.ad.a.c
    protected final void a(MediaView mediaView) {
        if (this.w == null) {
            return;
        }
        mediaView.a(this.f17576q, this.w, new sg.bigo.ads.core.g.a() { // from class: sg.bigo.ads.ad.a.d.2
            @Override // sg.bigo.ads.core.g.a
            public final void a(String str, int[] iArr) {
                d.a(d.this, str, iArr);
            }
        });
        VideoController videoController = mediaView.getVideoController();
        if (videoController != null) {
            videoController.mute(this.f17602b.f18299b.h());
        }
    }

    @Override // sg.bigo.ads.ad.b
    public final void b(Point point, int i2, int i3, sg.bigo.ads.api.core.e eVar) {
        super.b(point, i2, i3, eVar);
        sg.bigo.ads.core.player.c cVar = this.v;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // sg.bigo.ads.ad.a.c, sg.bigo.ads.ad.b
    public final void d() {
        super.d();
        sg.bigo.ads.core.player.c cVar = this.v;
        if (cVar != null) {
            sg.bigo.ads.api.core.n nVar = this.f17576q;
            if (!cVar.f20016b) {
                cVar.f20016b = true;
            }
            sg.bigo.ads.core.player.c.a(nVar, 1);
            Iterator<sg.bigo.ads.core.f.a.n> it = cVar.f20015a.f19675a.iterator();
            while (it.hasNext()) {
                cVar.a(it.next(), "va_show");
            }
        }
    }

    @Override // sg.bigo.ads.ad.a.c, sg.bigo.ads.ad.c, sg.bigo.ads.ad.b, sg.bigo.ads.api.Ad
    public void destroy() {
        VideoController videoController = getVideoController();
        if (videoController != null) {
            videoController.setVideoLifeCallback(null);
        }
        super.destroy();
        sg.bigo.ads.core.player.c cVar = this.v;
        if (cVar != null) {
            if (cVar.f20017c && !cVar.f20016b) {
                cVar.f20016b = true;
            }
            if (cVar.f20015a != null) {
                Iterator<sg.bigo.ads.core.f.a.n> it = cVar.f20015a.f19686l.iterator();
                while (it.hasNext()) {
                    cVar.a(it.next(), "va_des");
                }
            }
            sg.bigo.ads.common.k.a.a(0, 3, "AdTracker", "destroy");
            cVar.f20019e = null;
        }
        this.f17588n = null;
    }

    @Override // sg.bigo.ads.ad.a.c, sg.bigo.ads.api.NativeAd
    public NativeAd.CreativeType getCreativeType() {
        return NativeAd.CreativeType.VIDEO;
    }

    @Override // sg.bigo.ads.ad.a.c, sg.bigo.ads.api.NativeAd
    public VideoController getVideoController() {
        if (this.t != null) {
            return this.t.getVideoController();
        }
        return null;
    }

    @Override // sg.bigo.ads.ad.a.c
    protected final List<sg.bigo.ads.core.c.a> u() {
        List<sg.bigo.ads.core.c.a> list;
        p pVar = this.w;
        return (pVar == null || (list = pVar.B) == null || list.size() <= 0) ? super.u() : list;
    }

    @Override // sg.bigo.ads.ad.a.c
    protected final boolean v() {
        return this.f17576q.aA();
    }

    public final boolean x() {
        String aB = this.f17576q.aB();
        return !TextUtils.isEmpty(aB) && URLUtil.isNetworkUrl(aB);
    }

    public final Pair<Boolean, Boolean> y() {
        boolean z;
        Pair<Boolean, Boolean> pair = this.f17589o;
        if (pair != null) {
            return pair;
        }
        p pVar = this.w;
        boolean z2 = false;
        if (pVar != null) {
            z = false;
            for (sg.bigo.ads.core.f.a.a aVar : pVar.A) {
                if (aVar != null) {
                    a.C0366a a2 = sg.bigo.ads.core.f.a.a.a(aVar.f19603b);
                    if (!z2 && a2 != null && a2.a()) {
                        this.f17576q.a(a2);
                        z2 = true;
                    }
                    a.C0366a a3 = sg.bigo.ads.core.f.a.a.a(aVar.f19602a);
                    if (!z && a3 != null && a3.a()) {
                        this.f17576q.b(a3);
                        z = true;
                    }
                }
            }
        } else {
            z = false;
        }
        Pair<Boolean, Boolean> pair2 = new Pair<>(Boolean.valueOf(z2), Boolean.valueOf(z));
        this.f17589o = pair2;
        return pair2;
    }
}
