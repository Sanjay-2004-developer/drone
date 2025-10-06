package sg.bigo.ads.p447ad.p448a;

import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import com.iab.omid.library.bigosg.p294b.p295a.C6602b;
import com.iab.omid.library.bigosg.p296c.C6622f;
import com.iab.omid.library.bigosg.p298e.C6628b;
import com.iab.omid.library.bigosg.p298e.C6630d;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.File;
import java.net.URI;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdOptionsView;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.api.core.C9006b;
import sg.bigo.ads.api.core.C9009e;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.api.p454a.C8996f;
import sg.bigo.ads.api.p454a.InterfaceC8995e;
import sg.bigo.ads.common.C9077j;
import sg.bigo.ads.common.p461d.C9039a;
import sg.bigo.ads.common.p461d.C9041b;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p475m.C9105c;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.core.p497c.C9249a;
import sg.bigo.ads.core.p497c.C9250b;
import sg.bigo.ads.core.p498d.C9252a;
import sg.bigo.ads.core.p504f.p505a.C9269a;
import sg.bigo.ads.core.p504f.p505a.C9288e;
import sg.bigo.ads.core.p504f.p505a.C9293j;
import sg.bigo.ads.core.p504f.p505a.C9294k;
import sg.bigo.ads.core.p504f.p505a.C9297n;
import sg.bigo.ads.core.p504f.p505a.C9299p;
import sg.bigo.ads.core.p504f.p505a.EnumC9289f;
import sg.bigo.ads.core.p508g.InterfaceC9301a;
import sg.bigo.ads.core.player.C9330a;
import sg.bigo.ads.core.player.C9347c;
import sg.bigo.ads.p447ad.AbstractC8940b;

/* renamed from: sg.bigo.ads.ad.a.d */
/* loaded from: classes4.dex */
public class C8937d extends C8936c {

    /* renamed from: n */
    private C9330a.a f25290n;

    /* renamed from: o */
    private Pair<Boolean, Boolean> f25291o;

    /* renamed from: v */
    public C9347c f25292v;

    /* renamed from: w */
    public C9299p f25293w;

    public C8937d(C9011g c9011g) {
        super(c9011g);
    }

    /* renamed from: a */
    static /* synthetic */ int m29518a(C8937d c8937d, String str) {
        if (C9132q.m30789a((CharSequence) str)) {
            return 10074;
        }
        int mo30010f = c8937d.f25308b.f26071b.mo30010f();
        InterfaceC8995e interfaceC8995e = C8996f.f26026a;
        C9294k c9294k = new C9294k(mo30010f, (interfaceC8995e == null || interfaceC8995e.mo29999m() == null) ? 0 : interfaceC8995e.mo29999m().mo29981a());
        C9299p m31324a = c9294k.m31324a(str);
        int i2 = c9294k.f27520a;
        String str2 = c9294k.f27522c;
        long j2 = c9294k.f27521b;
        if (m31324a != null && m31324a.f27557n != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(m31324a.f27557n.f27497c.hashCode());
            m31324a.f27558o = sb.toString();
            c8937d.f25292v = new C9347c(m31324a, c8937d.f25310d);
            c8937d.f25276q.mo30174a(m31324a);
            c8937d.f25293w = m31324a;
            c8937d.m29529y();
            C9252a.m31135a(c8937d.f25276q, i2, j2);
            return 0;
        }
        C9288e c9288e = c9294k.f27523d;
        List<C9297n> list = c9294k.f27524e;
        if (c9288e == null) {
            return 10075;
        }
        int i3 = c9288e.f27504a;
        if (i3 == 10062) {
            EnumC9289f enumC9289f = EnumC9289f.NO_ADS_VAST_RESPONSE;
        } else if (i3 == 10073) {
            EnumC9289f enumC9289f2 = EnumC9289f.WRAPPER_TIMEOUT;
        } else {
            EnumC9289f enumC9289f3 = EnumC9289f.XML_PARSING_ERROR;
        }
        C9347c.m31613a(list);
        C9252a.m31143a(c8937d.f25276q, i2, str2, j2, i3, c9288e.f27505b);
        return i3;
    }

    /* renamed from: a */
    static /* synthetic */ void m29522a(C8937d c8937d, String str, int[] iArr) {
        VideoController videoController;
        VideoController.VideoLifeCallback videoLifeCallback;
        VideoController.InterfaceC8988b interfaceC8988b;
        VideoController.InterfaceC8989c interfaceC8989c;
        videoController = c8937d.getVideoController();
        if (videoController != null) {
            videoLifeCallback = videoController.getVideoLifeCallback();
            interfaceC8988b = videoController.getLoadHTMLCallback();
            interfaceC8989c = videoController.getProgressChangeListener();
        } else {
            videoLifeCallback = null;
            interfaceC8988b = null;
            interfaceC8989c = null;
        }
        str.hashCode();
        switch (str) {
            case "AdClosed":
                C9347c c9347c = c8937d.f25292v;
                if (c9347c != null) {
                    c9347c.m31619a(c9347c.f27921a.f27548e, "va_close");
                    break;
                }
                break;
            case "AdLoaded":
                C9347c c9347c2 = c8937d.f25292v;
                if (c9347c2 != null) {
                    c9347c2.f27923c = true;
                    break;
                }
                break;
            case "AdVideoBuffered":
                if (videoLifeCallback instanceof VideoController.InterfaceC8987a) {
                    ((VideoController.InterfaceC8987a) videoLifeCallback).mo29748b();
                    break;
                }
                break;
            case "AdBackupImgTimeout":
                C9252a.m31155a(c8937d.f25308b.f26070a, new AdError(2006, "video is not ready in 5s when fix time strategy"), c8937d.mo29562i());
                if (interfaceC8988b != null) {
                    interfaceC8988b.mo29750b();
                    break;
                }
                break;
            case "AdVideoComplete":
                if (videoLifeCallback != null) {
                    videoLifeCallback.onVideoEnd();
                }
                C9347c c9347c3 = c8937d.f25292v;
                if (c9347c3 != null) {
                    InterfaceC9018n interfaceC9018n = c8937d.f25276q;
                    c9347c3.m31619a(c9347c3.f27921a.f27547d, "va_comp");
                    c9347c3.m31619a(c9347c3.f27921a.f27545b, "va_prog1");
                    c9347c3.m31619a(c9347c3.f27921a.f27546c, "va_prog2");
                    if (!c9347c3.f27927g) {
                        c9347c3.f27927g = true;
                        C9347c.m31614a(interfaceC9018n, 6);
                        if (c9347c3.f27925e != null) {
                            c9347c3.f27925e.m31100a(C9250b.b.f27326d);
                        }
                    }
                }
                if (C9006b.m30069e(c8937d.f25276q.mo30123u()) && c8937d.f25308b.f26071b.mo30011g() && videoController != null) {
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
                    C9347c c9347c4 = c8937d.f25292v;
                    if (c9347c4 != null) {
                        C9347c.m31614a(c8937d.f25276q, i2 != 0 ? 17 : 7);
                        if (c9347c4.f27921a != null) {
                            Iterator<C9293j> it = c9347c4.f27921a.f27550g.iterator();
                            while (it.hasNext()) {
                                C9293j next = it.next();
                                if ((i2 == 0 && next.f27518a) || (i2 == 100 && !next.f27518a)) {
                                    c9347c4.m31617a(next, "va_mst");
                                    it.remove();
                                }
                            }
                        }
                        c9347c4.f27926f = i2 / 100 == 0;
                        if (c9347c4.f27925e != null) {
                            C9250b c9250b = c9347c4.f27925e;
                            float f2 = i2 / 100.0f;
                            if (c9250b.f27311a != null && c9250b.f27312b) {
                                C6602b c6602b = c9250b.f27311a;
                                C6602b.m19453a(f2);
                                C6630d.m19523b(c6602b.f13871a);
                                JSONObject jSONObject = new JSONObject();
                                C6628b.m19513a(jSONObject, "mediaPlayerVolume", Float.valueOf(f2));
                                C6628b.m19513a(jSONObject, "deviceVolume", Float.valueOf(C6622f.m19502a().f13971a));
                                c6602b.f13871a.f13935c.m19535a("volumeChange", jSONObject);
                                c9250b.m31102a("video volume change: ".concat(String.valueOf(f2)));
                                break;
                            }
                        }
                    }
                }
                break;
            case "AdSkipped":
                C9347c c9347c5 = c8937d.f25292v;
                if (c9347c5 != null) {
                    c9347c5.m31619a(c9347c5.f27921a.f27549f, "va_skip");
                    if (c9347c5.f27925e != null) {
                        c9347c5.f27925e.m31104b(C9250b.a.f27321e);
                        break;
                    }
                }
                break;
            case "AdError":
            case "AdVideoTooLate":
                C9347c c9347c6 = c8937d.f25292v;
                if (c9347c6 != null) {
                    InterfaceC9018n interfaceC9018n2 = c8937d.f25276q;
                    c9347c6.m31616a(EnumC9289f.GENERAL_LINEAR_AD_ERROR.f27513g, c9347c6.f27921a.f27554k);
                    C9347c.m31614a(interfaceC9018n2, 16);
                    if (iArr != null) {
                        c8937d.m29550a(2002, "Video error: " + iArr[0]);
                        break;
                    }
                }
                break;
            case "AdVideoPaused":
                if (videoLifeCallback != null) {
                    videoLifeCallback.onVideoPause();
                }
                C9347c c9347c7 = c8937d.f25292v;
                if (c9347c7 != null) {
                    c9347c7.f27924d = true;
                    Iterator<C9297n> it2 = c9347c7.f27921a.f27551h.iterator();
                    while (it2.hasNext()) {
                        c9347c7.m31617a(it2.next(), "va_pau");
                    }
                    if (c9347c7.f27925e != null) {
                        c9347c7.f27925e.m31104b(C9250b.a.f27317a);
                        break;
                    }
                }
                break;
            case "AdVideoStart":
                if (videoLifeCallback != null) {
                    videoLifeCallback.onVideoStart();
                }
                C9347c c9347c8 = c8937d.f25292v;
                break;
            case "AdVideoBuffering":
                if (videoLifeCallback instanceof VideoController.InterfaceC8987a) {
                    ((VideoController.InterfaceC8987a) videoLifeCallback).mo29747a();
                    break;
                }
                break;
            case "AdLoadHTMLforEndpage":
                if (interfaceC8988b != null) {
                    interfaceC8988b.mo29749a();
                    break;
                }
                break;
            case "AdVideoPlaying":
                if (videoLifeCallback != null) {
                    videoLifeCallback.onVideoPlay();
                }
                C9347c c9347c9 = c8937d.f25292v;
                if (c9347c9 != null && c9347c9.f27924d) {
                    c9347c9.f27924d = false;
                    Iterator<C9297n> it3 = c9347c9.f27921a.f27552i.iterator();
                    while (it3.hasNext()) {
                        c9347c9.m31617a(it3.next(), "va_res");
                    }
                    if (c9347c9.f27925e != null) {
                        c9347c9.f27925e.m31104b(C9250b.a.f27318b);
                        break;
                    }
                }
                break;
            case "AdRemainingTimeChange":
                if (iArr != null && iArr.length > 2) {
                    C9347c c9347c10 = c8937d.f25292v;
                    if (c9347c10 != null) {
                        c9347c10.m31618a(iArr, c8937d.f25276q);
                    }
                    if (interfaceC8989c != null) {
                        interfaceC8989c.mo29936a(iArr[0], iArr[1]);
                        break;
                    }
                }
                break;
        }
    }

    /* renamed from: a */
    static /* synthetic */ boolean m29523a(C8937d c8937d, int i2) {
        return c8937d.f25276q.mo30123u() != 4 || i2 >= 5;
    }

    /* renamed from: b */
    static /* synthetic */ void m29524b(C8937d c8937d) {
        VideoController videoController = c8937d.getVideoController();
        if (videoController != null) {
            videoController.notifyResourceReady();
        }
    }

    /* renamed from: b */
    static /* synthetic */ void m29525b(C8937d c8937d, int i2) {
        c8937d.f25276q.mo30222f(i2 != 0 ? i2 != 1 ? i2 != 2 ? 0 : 3 : 4 : 1);
    }

    @Override // sg.bigo.ads.p447ad.p448a.C8936c
    /* renamed from: a */
    public final void mo29509a(ViewGroup viewGroup, MediaView mediaView, ImageView imageView, AdOptionsView adOptionsView, List<View> list, int i2, View... viewArr) {
        super.mo29509a(viewGroup, mediaView, imageView, adOptionsView, list, i2, viewArr);
        C9347c c9347c = this.f25292v;
        if (c9347c != null) {
            c9347c.f27925e = this.f25277r;
        }
    }

    @Override // sg.bigo.ads.p447ad.p448a.C8936c
    /* renamed from: a */
    public void mo29487a(final AbstractC8940b.a<NativeAd> aVar, int i2) {
        final InterfaceC9007c interfaceC9007c = this.f25308b.f26070a;
        if (!(interfaceC9007c instanceof InterfaceC9018n)) {
            aVar.mo29498a(this, 1006, IronSourceConstants.RV_CAP_PLACEMENT, "NativeVideo with invalid AdData class type.");
            return;
        }
        InterfaceC9018n.c mo30193ad = ((InterfaceC9018n) interfaceC9007c).mo30193ad();
        if (mo30193ad == null) {
            aVar.mo29498a(this, 1006, IronSourceConstants.RV_CAP_SESSION, "Missing media video.");
        } else {
            final String mo30231a = mo30193ad.mo30231a();
            C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.ad.a.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    int m29518a = C8937d.m29518a(C8937d.this, mo30231a);
                    if (m29518a != 0) {
                        aVar.mo29498a(C8937d.this, 1006, m29518a, "Invalid media video.");
                        return;
                    }
                    if (!C8937d.m29523a(C8937d.this, (int) ((C8937d.this.f25293w != null ? C8937d.this.f25293w.f27562s : 0L) / 1000))) {
                        aVar.mo29498a(C8937d.this, 1006, 1402, "Invalid video duration.");
                        return;
                    }
                    C8937d.this.f25290n = new C9330a.a() { // from class: sg.bigo.ads.ad.a.d.1.1
                        @Override // sg.bigo.ads.core.player.C9330a.a
                        /* renamed from: a */
                        public final void mo29530a(int i3) {
                            C8937d c8937d = C8937d.this;
                            InterfaceC9018n interfaceC9018n = C8937d.this.f25276q;
                            if (!c8937d.f25301x && !c8937d.f25302y && interfaceC9018n != null && interfaceC9018n.mo30175aA()) {
                                c8937d.f25302y = true;
                                C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.ad.a.e.1

                                    /* renamed from: a */
                                    final /* synthetic */ InterfaceC9018n f25303a;

                                    AnonymousClass1(InterfaceC9018n interfaceC9018n2) {
                                        r2 = interfaceC9018n2;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C9105c.c cVar;
                                        try {
                                            String m30517b = C9077j.m30517b(r2.mo30210au());
                                            if (TextUtils.isEmpty(m30517b)) {
                                                return;
                                            }
                                            File file = new File(URI.create(m30517b));
                                            if (!file.exists() || file.length() <= 0 || (cVar = C9105c.m30609a(BitmapFactory.decodeFile(file.getAbsolutePath())).m30615a().f26448a) == null) {
                                                return;
                                            }
                                            AbstractC8938e.this.f25300n = Integer.valueOf(cVar.f26459a);
                                        } catch (Throwable unused) {
                                        }
                                    }
                                });
                            }
                            C8937d.this.m29554a("is_cache", Boolean.valueOf(i3 == 0));
                            C8937d.this.f25276q.mo30184aJ();
                            C8937d.m29524b(C8937d.this);
                            if (C8937d.this.f25312f || C8937d.this.f25313g) {
                                return;
                            }
                            C8937d.m29525b(C8937d.this, i3);
                            aVar.mo29497a(C8937d.this);
                        }

                        @Override // sg.bigo.ads.core.player.C9330a.a
                        /* renamed from: a */
                        public final void mo29531a(String str, C9039a c9039a, long j2, boolean z) {
                            if (C8937d.this.f25312f || C8937d.this.f25313g) {
                                return;
                            }
                            C8937d.this.f25276q.mo30222f(2);
                            if (interfaceC9007c.mo30123u() != 1) {
                                aVar.mo29499a(C8937d.this, 1006, 10202, "video download failed and no backup creative resource.", z);
                                return;
                            }
                            if (((Boolean) C8937d.this.m29529y().first).booleanValue() || C8937d.this.m29528x()) {
                                aVar.mo29497a(C8937d.this);
                            } else if (z) {
                                if (c9039a != null) {
                                    C9252a.m31154a(C8937d.this.f25276q, c9039a.f26170b, str, j2, c9039a.f26174f / 1024, 2, "video", c9039a.f26182n);
                                }
                                aVar.mo29498a(C8937d.this, 1006, 10202, "video download failed and no backup creative resource.");
                            }
                        }

                        @Override // sg.bigo.ads.core.player.C9330a.a
                        /* renamed from: b */
                        public final void mo29532b(int i3) {
                            InterfaceC9018n interfaceC9018n;
                            int i4;
                            if (C8937d.this.f25312f || C8937d.this.f25313g) {
                                return;
                            }
                            if (C8937d.this.f25276q.mo30211av()) {
                                interfaceC9018n = C8937d.this.f25276q;
                                i4 = 3;
                            } else {
                                interfaceC9018n = C8937d.this.f25276q;
                                i4 = 4;
                            }
                            interfaceC9018n.mo30222f(i4);
                            aVar.mo29498a(C8937d.this, 1006, i3, "Failed to download media video.");
                        }
                    };
                    final C9330a m31513a = C9330a.m31513a();
                    final InterfaceC9018n interfaceC9018n = C8937d.this.f25276q;
                    final C9330a.a aVar2 = C8937d.this.f25290n;
                    if (!m31513a.f27789b.get()) {
                        C9041b.m30312a("please execute initAdResource first", (C9039a) null);
                    } else if (C9060c.m30443a()) {
                        m31513a.m31520a(interfaceC9018n, aVar2);
                    } else {
                        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.player.a.1

                            /* renamed from: a */
                            final /* synthetic */ InterfaceC9018n f27796a;

                            /* renamed from: b */
                            final /* synthetic */ a f27797b;

                            public AnonymousClass1(final InterfaceC9018n interfaceC9018n2, final a aVar22) {
                                r2 = interfaceC9018n2;
                                r3 = aVar22;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                C9330a.this.m31520a(r2, r3);
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // sg.bigo.ads.p447ad.p448a.C8936c
    /* renamed from: a */
    protected final void mo29511a(MediaView mediaView) {
        if (this.f25293w == null) {
            return;
        }
        mediaView.m29973a(this.f25276q, this.f25293w, new InterfaceC9301a() { // from class: sg.bigo.ads.ad.a.d.2
            @Override // sg.bigo.ads.core.p508g.InterfaceC9301a
            /* renamed from: a */
            public final void mo29533a(String str, int[] iArr) {
                C8937d.m29522a(C8937d.this, str, iArr);
            }
        });
        VideoController videoController = mediaView.getVideoController();
        if (videoController != null) {
            videoController.mute(this.f25308b.f26071b.mo30012h());
        }
    }

    @Override // sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: b */
    public final void mo29527b(Point point, int i2, int i3, C9009e c9009e) {
        super.mo29527b(point, i2, i3, c9009e);
        C9347c c9347c = this.f25292v;
        if (c9347c != null) {
            c9347c.m31615a();
        }
    }

    @Override // sg.bigo.ads.p447ad.p448a.C8936c, sg.bigo.ads.p447ad.AbstractC8940b
    /* renamed from: d */
    public final void mo29512d() {
        super.mo29512d();
        C9347c c9347c = this.f25292v;
        if (c9347c != null) {
            InterfaceC9018n interfaceC9018n = this.f25276q;
            if (!c9347c.f27922b) {
                c9347c.f27922b = true;
            }
            C9347c.m31614a(interfaceC9018n, 1);
            Iterator<C9297n> it = c9347c.f27921a.f27544a.iterator();
            while (it.hasNext()) {
                c9347c.m31617a(it.next(), "va_show");
            }
        }
    }

    @Override // sg.bigo.ads.p447ad.p448a.C8936c, sg.bigo.ads.p447ad.AbstractC8950c, sg.bigo.ads.p447ad.AbstractC8940b, sg.bigo.ads.api.InterfaceC8983Ad
    public void destroy() {
        VideoController videoController = getVideoController();
        if (videoController != null) {
            videoController.setVideoLifeCallback(null);
        }
        super.destroy();
        C9347c c9347c = this.f25292v;
        if (c9347c != null) {
            if (c9347c.f27923c && !c9347c.f27922b) {
                c9347c.f27922b = true;
            }
            if (c9347c.f27921a != null) {
                Iterator<C9297n> it = c9347c.f27921a.f27555l.iterator();
                while (it.hasNext()) {
                    c9347c.m31617a(it.next(), "va_des");
                }
            }
            C9080a.m30531a(0, 3, "AdTracker", "destroy");
            c9347c.f27925e = null;
        }
        this.f25290n = null;
    }

    @Override // sg.bigo.ads.p447ad.p448a.C8936c, sg.bigo.ads.api.NativeAd
    public NativeAd.CreativeType getCreativeType() {
        return NativeAd.CreativeType.VIDEO;
    }

    @Override // sg.bigo.ads.p447ad.p448a.C8936c, sg.bigo.ads.api.NativeAd
    public VideoController getVideoController() {
        if (this.f25279t != null) {
            return this.f25279t.getVideoController();
        }
        return null;
    }

    @Override // sg.bigo.ads.p447ad.p448a.C8936c
    /* renamed from: u */
    protected final List<C9249a> mo29515u() {
        List<C9249a> list;
        C9299p c9299p = this.f25293w;
        return (c9299p == null || (list = c9299p.f27542B) == null || list.size() <= 0) ? super.mo29515u() : list;
    }

    @Override // sg.bigo.ads.p447ad.p448a.C8936c
    /* renamed from: v */
    protected final boolean mo29516v() {
        return this.f25276q.mo30175aA();
    }

    /* renamed from: x */
    public final boolean m29528x() {
        String mo30176aB = this.f25276q.mo30176aB();
        return !TextUtils.isEmpty(mo30176aB) && URLUtil.isNetworkUrl(mo30176aB);
    }

    /* renamed from: y */
    public final Pair<Boolean, Boolean> m29529y() {
        boolean z;
        Pair<Boolean, Boolean> pair = this.f25291o;
        if (pair != null) {
            return pair;
        }
        C9299p c9299p = this.f25293w;
        boolean z2 = false;
        if (c9299p != null) {
            z = false;
            for (C9269a c9269a : c9299p.f27541A) {
                if (c9269a != null) {
                    C9269a.a m31271a = C9269a.m31271a(c9269a.f27469b);
                    if (!z2 && m31271a != null && m31271a.m31273a()) {
                        this.f25276q.mo30173a(m31271a);
                        z2 = true;
                    }
                    C9269a.a m31271a2 = C9269a.m31271a(c9269a.f27468a);
                    if (!z && m31271a2 != null && m31271a2.m31273a()) {
                        this.f25276q.mo30218b(m31271a2);
                        z = true;
                    }
                }
            }
        } else {
            z = false;
        }
        Pair<Boolean, Boolean> pair2 = new Pair<>(Boolean.valueOf(z2), Boolean.valueOf(z));
        this.f25291o = pair2;
        return pair2;
    }
}
