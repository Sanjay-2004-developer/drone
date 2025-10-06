package com.mbridge.msdk.video.bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.adsession.media.Position;
import com.iab.omid.library.mmadbridge.adsession.media.VastProperties;
import com.mbridge.msdk.dycreator.baseview.cusview.SoundImageView;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.PlayerErrorConstant;
import com.mbridge.msdk.playercommon.PlayerView;
import com.mbridge.msdk.video.bt.a.c;
import com.mbridge.msdk.widget.FeedBackButton;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MBridgeBTVideoView extends BTBaseView {
    private static boolean K = false;
    private AdSession A;
    private MediaEvents B;
    private AdEvents C;
    private a D;
    private int E;
    private int F;
    private boolean G;
    private int H;
    private int I;
    private String J;
    private boolean L;
    private boolean M;
    private boolean N;
    private RelativeLayout O;
    private ProgressBar P;

    /* renamed from: p, reason: collision with root package name */
    private PlayerView f15984p;

    /* renamed from: q, reason: collision with root package name */
    private SoundImageView f15985q;

    /* renamed from: r, reason: collision with root package name */
    private TextView f15986r;

    /* renamed from: s, reason: collision with root package name */
    private View f15987s;
    private FeedBackButton t;
    private ImageView u;
    private WebView v;
    private com.mbridge.msdk.videocommon.download.a w;
    private int x;
    private int y;
    private int z;

    public void setCreateWebView(WebView webView) {
        this.v = webView;
    }

    public void setOrientation(int i2) {
        this.I = i2;
    }

    public MBridgeBTVideoView(Context context) {
        super(context);
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.E = 2;
        this.G = false;
        this.H = 2;
        this.I = 1;
        this.L = false;
        this.M = false;
        this.N = false;
    }

    public MBridgeBTVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.E = 2;
        this.G = false;
        this.H = 2;
        this.I = 1;
        this.L = false;
        this.M = false;
        this.N = false;
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView
    public void setCampaign(CampaignEx campaignEx) {
        super.setCampaign(campaignEx);
        if (campaignEx != null && campaignEx.getVideoCompleteTime() > 0) {
            this.f15986r.setBackgroundResource(t.a(b.d().g(), "mbridge_reward_video_time_count_num_bg", "drawable"));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, af.b(b.d().g(), 30.0f));
            int b2 = af.b(b.d().g(), 5.0f);
            layoutParams.setMargins(b2, 0, 0, 0);
            this.f15986r.setPadding(b2, 0, b2, 0);
            this.f15986r.setLayoutParams(layoutParams);
            return;
        }
        this.f15986r.setBackgroundResource(t.a(b.d().g(), "mbridge_reward_shape_progress", "drawable"));
        this.f15986r.setWidth(af.b(b.d().g(), 30.0f));
    }

    public void soundOperate(int i2, int i3, String str) {
        if (this.f15926h) {
            this.E = i2;
            if (i2 == 1) {
                this.f15985q.setSoundStatus(false);
                this.f15984p.closeSound();
            } else if (i2 == 2) {
                this.f15985q.setSoundStatus(true);
                this.f15984p.openSound();
            }
            if (i3 == 1) {
                this.f15985q.setVisibility(8);
            } else if (i3 == 2) {
                this.f15985q.setVisibility(0);
            }
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView
    public void init(Context context) {
        int findLayout = findLayout("mbridge_reward_videoview_item");
        if (findLayout > 0) {
            this.f15924f.inflate(findLayout, this);
            this.f15926h = b();
            if (!this.f15926h) {
                aa.d(BTBaseView.TAG, "MBridgeVideoView init fail");
            }
            a();
        }
        K = false;
    }

    public void onResume() {
        PlayerView playerView = this.f15984p;
        if (playerView != null) {
            playerView.setIsCovered(false);
            this.f15984p.setDesk(true);
            if (this.M) {
                this.f15984p.start(true);
            }
        }
    }

    public void onPause() {
        PlayerView playerView = this.f15984p;
        if (playerView != null) {
            boolean isPlayIng = playerView.isPlayIng();
            this.M = isPlayIng;
            this.f15984p.setIsBTVideoPlaying(isPlayIng);
            this.f15984p.onPause();
        }
    }

    public void onStop() {
        PlayerView playerView = this.f15984p;
        if (playerView != null) {
            playerView.setIsCovered(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        View rootView;
        super.onAttachedToWindow();
        if (!this.N) {
            this.H = c.a().e(this.f15921c);
        }
        View view = this.f15987s;
        if (view != null) {
            view.setVisibility(this.y == 0 ? 8 : 0);
        }
        SoundImageView soundImageView = this.f15985q;
        if (soundImageView != null) {
            soundImageView.setVisibility(this.z == 0 ? 8 : 0);
        }
        if (this.f15920b != null) {
            this.f15920b.setCampaignUnitId(this.f15921c);
            com.mbridge.msdk.foundation.c.b.a().a(this.f15921c + "_1", this.f15920b);
        }
        TextView textView = this.f15986r;
        if (textView != null) {
            textView.setVisibility(this.x != 0 ? 0 : 8);
            if (this.f15986r.getVisibility() == 0 && com.mbridge.msdk.foundation.c.b.a().b()) {
                com.mbridge.msdk.foundation.c.b.a().a(this.f15921c + "_1", this.t);
            }
        }
        if (this.A == null || (rootView = getRootView()) == null) {
            return;
        }
        this.A.removeFriendlyObstruction(rootView);
    }

    public boolean playMute() {
        try {
            PlayerView playerView = this.f15984p;
            if (playerView != null && this.v != null) {
                playerView.closeSound();
                this.f15985q.setSoundStatus(false);
                this.E = 1;
                try {
                    MediaEvents mediaEvents = this.B;
                    if (mediaEvents != null) {
                        mediaEvents.volumeChange(0.0f);
                    }
                } catch (IllegalArgumentException e2) {
                    aa.a("OMSDK", e2.getMessage());
                }
                a(this.v, "onPlayerMute", this.f15922d);
                return true;
            }
        } catch (Exception e3) {
            aa.d(BTBaseView.TAG, e3.getMessage());
        }
        return false;
    }

    public int getMute() {
        return this.E;
    }

    public boolean playUnMute() {
        try {
            PlayerView playerView = this.f15984p;
            if (playerView == null || this.v == null) {
                return false;
            }
            playerView.openSound();
            this.f15985q.setSoundStatus(true);
            this.E = 2;
            try {
                MediaEvents mediaEvents = this.B;
                if (mediaEvents != null) {
                    mediaEvents.volumeChange(1.0f);
                }
            } catch (IllegalArgumentException e2) {
                aa.a("OMSDK", e2.getMessage());
            }
            a(this.v, "onUnmute", this.f15922d);
            return true;
        } catch (Exception e3) {
            aa.d(BTBaseView.TAG, e3.getMessage());
            return false;
        }
    }

    public void play() {
        a aVar;
        try {
            if (!this.N) {
                String c2 = c();
                this.J = c2;
                this.f15984p.initVFPData(c2, this.f15920b.getVideoUrlEncode(), this.D);
                if (this.H == 1) {
                    playMute();
                } else {
                    playUnMute();
                }
                try {
                    AdEvents adEvents = this.C;
                    if (adEvents != null) {
                        adEvents.impressionOccurred();
                    }
                    if (this.B != null) {
                        float duration = this.f15984p.getDuration();
                        if (duration == 0.0f && this.f15920b != null) {
                            duration = this.f15920b.getVideoLength();
                        }
                        this.B.start(duration, getMute() == 2 ? 1.0f : 0.0f);
                        aa.a("omsdk", "play: videoEvents.start()");
                    }
                } catch (IllegalArgumentException e2) {
                    aa.a(BTBaseView.TAG, e2.getMessage());
                }
                if (!this.f15984p.playVideo() && (aVar = this.D) != null) {
                    aVar.onPlayError("play video failed");
                }
                this.N = true;
                return;
            }
            if (this.G) {
                this.f15984p.playVideo(0);
                this.G = false;
            } else {
                this.f15984p.start(false);
            }
            try {
                MediaEvents mediaEvents = this.B;
                if (mediaEvents != null) {
                    mediaEvents.resume();
                    aa.a("omsdk", "play:  videoEvents.resume()");
                }
            } catch (IllegalArgumentException e3) {
                aa.a(BTBaseView.TAG, e3.getMessage());
            }
            WebView webView = this.v;
            if (webView != null) {
                a(webView, "onPlayerPlay", this.f15922d);
                return;
            }
            return;
        } catch (Exception e4) {
            aa.b(BTBaseView.TAG, e4.getMessage(), e4);
        }
        aa.b(BTBaseView.TAG, e4.getMessage(), e4);
    }

    public void resume() {
        try {
            PlayerView playerView = this.f15984p;
            if (playerView != null) {
                if (this.G) {
                    playerView.playVideo(0);
                    this.G = false;
                } else {
                    playerView.onResume();
                }
                try {
                    MediaEvents mediaEvents = this.B;
                    if (mediaEvents != null) {
                        mediaEvents.resume();
                        aa.a("omsdk", "play:  videoEvents.resume()");
                    }
                } catch (IllegalArgumentException e2) {
                    aa.a(BTBaseView.TAG, e2.getMessage());
                }
                WebView webView = this.v;
                if (webView != null) {
                    a(webView, "onPlayerResume", this.f15922d);
                }
            }
        } catch (Exception e3) {
            aa.d(BTBaseView.TAG, e3.getMessage());
        }
    }

    public void pause() {
        try {
            PlayerView playerView = this.f15984p;
            if (playerView != null) {
                playerView.pause();
                MediaEvents mediaEvents = this.B;
                if (mediaEvents != null) {
                    mediaEvents.pause();
                    aa.a("omsdk", "play:  videoEvents.pause()");
                }
                WebView webView = this.v;
                if (webView != null) {
                    a(webView, "onPlayerPause", this.f15922d);
                }
            }
        } catch (Exception e2) {
            aa.b(BTBaseView.TAG, e2.getMessage(), e2);
        }
    }

    public void stop() {
        try {
            PlayerView playerView = this.f15984p;
            if (playerView != null) {
                playerView.pause();
                this.f15984p.stop();
                this.G = true;
                WebView webView = this.v;
                if (webView != null) {
                    a(webView, "onPlayerStop", this.f15922d);
                }
            }
        } catch (Exception e2) {
            aa.b(BTBaseView.TAG, e2.getMessage(), e2);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView
    public void onDestory() {
        try {
            PlayerView playerView = this.f15984p;
            if (playerView != null) {
                playerView.setOnClickListener(null);
                this.f15984p.release();
                this.f15984p = null;
                m.a().a("2000146", this.f15920b, new HashMap());
            }
            SoundImageView soundImageView = this.f15985q;
            if (soundImageView != null) {
                soundImageView.setOnClickListener(null);
            }
            View view = this.f15987s;
            if (view != null) {
                view.setOnClickListener(null);
            }
            if (this.v != null) {
                this.v = null;
            }
            if (this.A != null) {
                this.A = null;
            }
            if (this.B != null) {
                this.B = null;
            }
            setOnClickListener(null);
        } catch (Throwable th) {
            aa.a(BTBaseView.TAG, th.getMessage());
        }
    }

    private boolean b() {
        try {
            this.f15984p = (PlayerView) findViewById(findID("mbridge_vfpv"));
            this.f15985q = (SoundImageView) findViewById(findID("mbridge_sound_switch"));
            this.f15986r = (TextView) findViewById(findID("mbridge_tv_count"));
            this.f15987s = findViewById(findID("mbridge_rl_playing_close"));
            this.O = (RelativeLayout) findViewById(findID("mbridge_top_control"));
            this.P = (ProgressBar) findViewById(findID("mbridge_video_progress_bar"));
            this.t = (FeedBackButton) findViewById(findID("mbridge_native_endcard_feed_btn"));
            this.u = (ImageView) findViewById(findID("mbridge_iv_link"));
            this.f15984p.setIsBTVideo(true);
            return isNotNULL(this.f15984p, this.f15985q, this.f15986r, this.f15987s);
        } catch (Throwable th) {
            aa.b(BTBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    private String c() {
        String str = "";
        try {
            str = this.f15920b.getVideoUrlEncode();
            com.mbridge.msdk.videocommon.download.a aVar = this.w;
            if (aVar == null) {
                return str;
            }
            String h2 = aVar.h();
            return !ak.a(h2) ? new File(h2).exists() ? h2 : str : str;
        } catch (Throwable th) {
            aa.b(BTBaseView.TAG, th.getMessage(), th);
            return str;
        }
    }

    private int d() {
        try {
            com.mbridge.msdk.videocommon.d.a b2 = com.mbridge.msdk.videocommon.d.b.a().b();
            if (b2 == null) {
                com.mbridge.msdk.videocommon.d.b.a().c();
            }
            r1 = b2 != null ? (int) b2.h() : 5;
            aa.b(BTBaseView.TAG, "MBridgeBaseView buffetTimeout:" + r1);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return r1;
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView
    protected final void a() {
        super.a();
        if (this.f15926h) {
            this.f15985q.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTVideoView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    boolean isSilent = MBridgeBTVideoView.this.f15984p.isSilent();
                    if (MBridgeBTVideoView.this.v != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", BTBaseView.f15917n);
                            jSONObject.put("id", MBridgeBTVideoView.this.f15922d);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(CampaignEx.JSON_NATIVE_VIDEO_MUTE, MBridgeBTVideoView.this.E);
                            jSONObject.put("data", jSONObject2);
                            g.a().a(MBridgeBTVideoView.this.v, "onPlayerMuteBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                            aa.a("OperateViews", "onPlayerMuteBtnClicked isMute = " + isSilent + " mute = " + MBridgeBTVideoView.this.E);
                        } catch (Exception e2) {
                            c.a().a(MBridgeBTVideoView.this.v, e2.getMessage());
                        }
                    }
                }
            });
            this.f15987s.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTVideoView.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeBTVideoView.this.v != null) {
                        BTBaseView.a(MBridgeBTVideoView.this.v, "onPlayerCloseBtnClicked", MBridgeBTVideoView.this.f15922d);
                    }
                }
            });
            setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTVideoView.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeBTVideoView.this.B != null) {
                        MBridgeBTVideoView.this.B.adUserInteraction(InteractionType.CLICK);
                    }
                    if (MBridgeBTVideoView.this.v != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", BTBaseView.f15917n);
                            jSONObject.put("id", MBridgeBTVideoView.this.f15922d);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("x", String.valueOf(view.getX()));
                            jSONObject2.put("y", String.valueOf(view.getY()));
                            jSONObject.put("data", jSONObject2);
                            g.a().a(MBridgeBTVideoView.this.v, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        } catch (Exception unused) {
                            c.a().a(MBridgeBTVideoView.this.v, "onClicked", MBridgeBTVideoView.this.f15922d);
                        }
                    }
                }
            });
        }
    }

    private static final class a extends DefaultVideoPlayerStatusListener {

        /* renamed from: a, reason: collision with root package name */
        private MBridgeBTVideoView f15991a;

        /* renamed from: b, reason: collision with root package name */
        private WebView f15992b;

        /* renamed from: c, reason: collision with root package name */
        private MediaEvents f15993c;

        /* renamed from: d, reason: collision with root package name */
        private String f15994d;

        /* renamed from: e, reason: collision with root package name */
        private String f15995e;

        /* renamed from: f, reason: collision with root package name */
        private int f15996f;

        /* renamed from: g, reason: collision with root package name */
        private int f15997g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f15998h;

        /* renamed from: l, reason: collision with root package name */
        private int f16002l;

        /* renamed from: m, reason: collision with root package name */
        private int f16003m;

        /* renamed from: i, reason: collision with root package name */
        private boolean f15999i = false;

        /* renamed from: j, reason: collision with root package name */
        private boolean f16000j = false;

        /* renamed from: k, reason: collision with root package name */
        private boolean f16001k = false;

        /* renamed from: n, reason: collision with root package name */
        private boolean f16004n = false;

        public a(MBridgeBTVideoView mBridgeBTVideoView, WebView webView, MediaEvents mediaEvents) {
            this.f15991a = mBridgeBTVideoView;
            this.f15992b = webView;
            this.f15993c = mediaEvents;
            if (mBridgeBTVideoView != null) {
                this.f15994d = mBridgeBTVideoView.f15922d;
                this.f15995e = mBridgeBTVideoView.f15921c;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x00a9 A[Catch: Exception -> 0x00b9, TryCatch #0 {Exception -> 0x00b9, blocks: (B:15:0x002f, B:17:0x003b, B:20:0x0048, B:21:0x009d, B:23:0x00a9, B:25:0x00b3, B:31:0x0073), top: B:14:0x002f }] */
        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(int r3, int r4) {
            /*
                r2 = this;
                java.lang.String r0 = "DefaultVideoPlayerStatusListener"
                r2.f16002l = r3
                r2.f16003m = r4
                com.mbridge.msdk.foundation.tools.ac r3 = com.mbridge.msdk.foundation.tools.ac.a()
                java.lang.String r4 = "h_c_r_w_p_c"
                r1 = 0
                boolean r3 = r3.a(r4, r1)
                if (r3 != 0) goto L15
                goto Lc5
            L15:
                int r3 = r2.f16002l
                r4 = 100
                if (r3 == r4) goto Lc5
                int r4 = r2.f16003m
                if (r4 != 0) goto Lc5
                boolean r4 = r2.f16004n
                if (r4 != 0) goto Lc5
                if (r3 == 0) goto Lc5
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r3 = r2.f15991a
                if (r3 == 0) goto Lc5
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r3.f15920b
                if (r3 != 0) goto L2f
                goto Lc5
            L2f:
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r3 = r2.f15991a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r3.f15920b     // Catch: java.lang.Exception -> Lb9
                int r3 = r3.getAdType()     // Catch: java.lang.Exception -> Lb9
                r4 = 94
                if (r3 == r4) goto L73
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r3 = r2.f15991a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r3.f15920b     // Catch: java.lang.Exception -> Lb9
                int r3 = r3.getAdType()     // Catch: java.lang.Exception -> Lb9
                r4 = 287(0x11f, float:4.02E-43)
                if (r3 != r4) goto L48
                goto L73
            L48:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb9
                r3.<init>()     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r4 = r2.f15991a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f15920b     // Catch: java.lang.Exception -> Lb9
                java.lang.String r4 = r4.getId()     // Catch: java.lang.Exception -> Lb9
                r3.append(r4)     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r4 = r2.f15991a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f15920b     // Catch: java.lang.Exception -> Lb9
                java.lang.String r4 = r4.getVideoUrlEncode()     // Catch: java.lang.Exception -> Lb9
                r3.append(r4)     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r4 = r2.f15991a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f15920b     // Catch: java.lang.Exception -> Lb9
                java.lang.String r4 = r4.getBidToken()     // Catch: java.lang.Exception -> Lb9
                r3.append(r4)     // Catch: java.lang.Exception -> Lb9
                java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> Lb9
                goto L9d
            L73:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb9
                r3.<init>()     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r4 = r2.f15991a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f15920b     // Catch: java.lang.Exception -> Lb9
                java.lang.String r4 = r4.getRequestId()     // Catch: java.lang.Exception -> Lb9
                r3.append(r4)     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r4 = r2.f15991a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f15920b     // Catch: java.lang.Exception -> Lb9
                java.lang.String r4 = r4.getId()     // Catch: java.lang.Exception -> Lb9
                r3.append(r4)     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r4 = r2.f15991a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f15920b     // Catch: java.lang.Exception -> Lb9
                java.lang.String r4 = r4.getVideoUrlEncode()     // Catch: java.lang.Exception -> Lb9
                r3.append(r4)     // Catch: java.lang.Exception -> Lb9
                java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> Lb9
            L9d:
                com.mbridge.msdk.videocommon.download.c r4 = com.mbridge.msdk.videocommon.download.c.getInstance()     // Catch: java.lang.Exception -> Lb9
                java.lang.String r1 = r2.f15995e     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.videocommon.download.a r3 = r4.a(r1, r3)     // Catch: java.lang.Exception -> Lb9
                if (r3 == 0) goto Lc5
                r3.o()     // Catch: java.lang.Exception -> Lb9
                r3 = 1
                r2.f16004n = r3     // Catch: java.lang.Exception -> Lb9
                boolean r3 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch: java.lang.Exception -> Lb9
                if (r3 == 0) goto Lc5
                java.lang.String r3 = "CDRate is : 0  and start download when player create!"
                com.mbridge.msdk.foundation.tools.aa.d(r0, r3)     // Catch: java.lang.Exception -> Lb9
                goto Lc5
            Lb9:
                r3 = move-exception
                boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r4 == 0) goto Lc5
                java.lang.String r3 = r3.getMessage()
                com.mbridge.msdk.foundation.tools.aa.d(r0, r3)
            Lc5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.module.MBridgeBTVideoView.a.a(int, int):void");
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayStarted(int i2) {
            super.onPlayStarted(i2);
            if (!this.f15998h) {
                this.f15991a.P.setMax(i2);
                WebView webView = this.f15992b;
                if (webView != null) {
                    BTBaseView.a(webView, "onPlayerPlay", this.f15994d);
                }
                this.f15998h = true;
            }
            boolean unused = MBridgeBTVideoView.K = false;
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayCompleted() {
            super.onPlayCompleted();
            if (this.f15991a.f15920b == null) {
                this.f15991a.f15986r.setText("0");
            } else if (this.f15991a.f15920b.getVideoCompleteTime() > 0) {
                this.f15991a.f15986r.setText(t.a(b.d().g(), "mbridge_reward_video_view_reward_time_complete", "string"));
            } else {
                this.f15991a.f15986r.setText("0");
            }
            this.f15991a.f15984p.setClickable(false);
            WebView webView = this.f15992b;
            if (webView != null) {
                BTBaseView.a(webView, "onPlayerFinish", this.f15994d);
            }
            MediaEvents mediaEvents = this.f15993c;
            if (mediaEvents != null) {
                mediaEvents.complete();
                aa.a("omsdk", "play:  videoEvents.complete()");
            }
            this.f15996f = this.f15997g;
            boolean unused = MBridgeBTVideoView.K = true;
            this.f15991a.stop();
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayError(String str) {
            super.onPlayError(str);
            if (this.f15992b != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", BTBaseView.f15918o);
                    jSONObject.put("id", this.f15994d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("error", str);
                    jSONObject2.put("id", this.f15994d);
                    jSONObject.put("data", jSONObject2);
                    g.a().a(this.f15992b, "onPlayerFailed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e2) {
                    c.a().a(this.f15992b, e2.getMessage());
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:65:0x0212 A[Catch: Exception -> 0x022c, TRY_LEAVE, TryCatch #0 {Exception -> 0x022c, blocks: (B:45:0x0183, B:47:0x0187, B:53:0x018f, B:55:0x0193, B:57:0x0198, B:59:0x01a4, B:62:0x01b1, B:63:0x0206, B:65:0x0212, B:69:0x01dc), top: B:44:0x0183 }] */
        /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onPlayProgress(int r10, int r11) {
            /*
                Method dump skipped, instructions count: 565
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.bt.module.MBridgeBTVideoView.a.onPlayProgress(int, int):void");
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onBufferingStart(String str) {
            try {
                super.onBufferingStart(str);
                MediaEvents mediaEvents = this.f15993c;
                if (mediaEvents != null) {
                    mediaEvents.bufferStart();
                }
                if ((str.equals(PlayerErrorConstant.PREPARE_TIMEOUT) || str.equals(PlayerErrorConstant.PLAYERING_TIMEOUT)) && this.f15992b != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", BTBaseView.f15917n);
                        jSONObject.put("id", this.f15994d);
                        jSONObject.put("data", new JSONObject());
                        g.a().a(this.f15992b, "onPlayerTimeout", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e2) {
                        c.a().a(this.f15992b, e2.getMessage());
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onBufferingEnd() {
            try {
                super.onBufferingEnd();
                MediaEvents mediaEvents = this.f15993c;
                if (mediaEvents != null) {
                    mediaEvents.bufferFinish();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlaySetDataSourceError(String str) {
            super.onPlaySetDataSourceError(str);
        }
    }

    public void setSoundImageViewVisble(int i2) {
        this.f15985q.setVisibility(i2 == 0 ? 4 : 0);
    }

    public void setCountDownTextViewVisable(int i2) {
        this.f15986r.setVisibility(i2 == 0 ? 4 : 0);
    }

    public void setCloseViewVisable(int i2) {
        this.f15987s.setVisibility(i2 == 0 ? 4 : 0);
    }

    public void setShowClose(int i2) {
        this.y = i2;
    }

    public void setProgressBarState(int i2) {
        ProgressBar progressBar = this.P;
        if (progressBar != null) {
            progressBar.setVisibility(i2 == 0 ? 8 : 0);
        }
    }

    public void setShowMute(int i2) {
        this.z = i2;
    }

    public void setShowTime(int i2) {
        this.x = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(int i2, int i3) {
        if (i3 != 0) {
            try {
                return af.a(Double.valueOf(i2 / i3)) + "";
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return i3 + "";
    }

    public void setVolume(float f2, float f3) {
        PlayerView playerView = this.f15984p;
        if (playerView != null) {
            playerView.setVolume(f2, f3);
        }
    }

    public void setPlaybackParams(float f2) {
        PlayerView playerView = this.f15984p;
        if (playerView != null) {
            playerView.setPlaybackParams(f2);
        }
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5) {
        if (i2 <= 0) {
            i2 = this.O.getPaddingLeft();
        }
        if (i3 <= 0) {
            i3 = this.O.getPaddingRight();
        }
        if (i4 <= 0) {
            i4 = this.O.getPaddingTop();
        }
        if (i5 <= 0) {
            i5 = this.O.getPaddingBottom();
        }
        aa.d(BTBaseView.TAG, "NOTCH BTVideoView " + String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)));
        this.O.setPadding(i2, i4, i3, i5);
    }

    public void preLoadData() {
        String str;
        int r2;
        if (this.f15920b.getAdType() == 94 || this.f15920b.getAdType() == 287) {
            str = this.f15920b.getRequestId() + this.f15920b.getId() + this.f15920b.getVideoUrlEncode();
        } else {
            str = this.f15920b.getId() + this.f15920b.getVideoUrlEncode() + this.f15920b.getBidToken();
        }
        com.mbridge.msdk.videocommon.download.a a2 = com.mbridge.msdk.videocommon.download.c.getInstance().a(this.f15921c, str);
        if (a2 != null) {
            this.w = a2;
        }
        this.F = d();
        try {
            if (this.f15920b != null && this.f15920b.isActiveOm()) {
                this.A = com.mbridge.msdk.a.b.a(getContext(), false, this.f15920b.getOmid(), this.f15920b.getRequestId(), this.f15920b.getId(), this.f15921c, "", this.f15920b.getRequestIdNotice());
            }
            AdSession adSession = this.A;
            if (adSession != null) {
                PlayerView playerView = this.f15984p;
                if (playerView != null) {
                    adSession.registerAdView(playerView);
                }
                SoundImageView soundImageView = this.f15985q;
                if (soundImageView != null) {
                    this.A.addFriendlyObstruction(soundImageView, FriendlyObstructionPurpose.OTHER, null);
                }
                TextView textView = this.f15986r;
                if (textView != null) {
                    this.A.addFriendlyObstruction(textView, FriendlyObstructionPurpose.OTHER, null);
                }
                View view = this.f15987s;
                if (view != null) {
                    this.A.addFriendlyObstruction(view, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
                }
                this.C = AdEvents.createAdEvents(this.A);
                this.B = MediaEvents.createMediaEvents(this.A);
                this.A.start();
                this.C.loaded(VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE));
            }
        } catch (Throwable th) {
            aa.a(BTBaseView.TAG, th.getMessage());
        }
        this.J = c();
        if (this.f15926h && !TextUtils.isEmpty(this.J) && this.f15920b != null) {
            AdSession adSession2 = this.A;
            if (adSession2 != null) {
                adSession2.registerAdView(this.f15984p);
                this.A.addFriendlyObstruction(this.f15985q, FriendlyObstructionPurpose.OTHER, null);
                this.A.addFriendlyObstruction(this.f15986r, FriendlyObstructionPurpose.OTHER, null);
                this.A.addFriendlyObstruction(this.f15987s, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
            }
            a aVar = new a(this, this.v, this.B);
            this.D = aVar;
            CampaignEx campaignEx = this.f15920b;
            if (campaignEx != null) {
                if (campaignEx.getReady_rate() != -1) {
                    r2 = campaignEx.getReady_rate();
                } else {
                    r2 = com.mbridge.msdk.videocommon.d.b.a().a(b.d().h(), this.f15921c, false).r();
                }
            } else {
                r2 = com.mbridge.msdk.videocommon.d.b.a().a(b.d().h(), this.f15921c, false).r();
            }
            aVar.a(r2, com.mbridge.msdk.videocommon.d.b.a().a(b.d().h(), this.f15921c, false).s());
            this.f15984p.setDesk(false);
            this.f15984p.initBufferIngParam(this.F);
            soundOperate(this.E, -1, null);
        }
        K = false;
    }
}
