package com.mbridge.msdk.video.p396bt.module;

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
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.p304a.C7312b;
import com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.PlayerErrorConstant;
import com.mbridge.msdk.playercommon.PlayerView;
import com.mbridge.msdk.video.p396bt.p397a.C8221c;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.download.C8524c;
import com.mbridge.msdk.videocommon.p423d.C8519a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.widget.FeedBackButton;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MBridgeBTVideoView extends BTBaseView {

    /* renamed from: K */
    private static boolean f23276K = false;

    /* renamed from: A */
    private AdSession f23277A;

    /* renamed from: B */
    private MediaEvents f23278B;

    /* renamed from: C */
    private AdEvents f23279C;

    /* renamed from: D */
    private C8251a f23280D;

    /* renamed from: E */
    private int f23281E;

    /* renamed from: F */
    private int f23282F;

    /* renamed from: G */
    private boolean f23283G;

    /* renamed from: H */
    private int f23284H;

    /* renamed from: I */
    private int f23285I;

    /* renamed from: J */
    private String f23286J;

    /* renamed from: L */
    private boolean f23287L;

    /* renamed from: M */
    private boolean f23288M;

    /* renamed from: N */
    private boolean f23289N;

    /* renamed from: O */
    private RelativeLayout f23290O;

    /* renamed from: P */
    private ProgressBar f23291P;

    /* renamed from: p */
    private PlayerView f23292p;

    /* renamed from: q */
    private SoundImageView f23293q;

    /* renamed from: r */
    private TextView f23294r;

    /* renamed from: s */
    private View f23295s;

    /* renamed from: t */
    private FeedBackButton f23296t;

    /* renamed from: u */
    private ImageView f23297u;

    /* renamed from: v */
    private WebView f23298v;

    /* renamed from: w */
    private C8522a f23299w;

    /* renamed from: x */
    private int f23300x;

    /* renamed from: y */
    private int f23301y;

    /* renamed from: z */
    private int f23302z;

    public void setCreateWebView(WebView webView) {
        this.f23298v = webView;
    }

    public void setOrientation(int i2) {
        this.f23285I = i2;
    }

    public MBridgeBTVideoView(Context context) {
        super(context);
        this.f23300x = 0;
        this.f23301y = 0;
        this.f23302z = 0;
        this.f23281E = 2;
        this.f23283G = false;
        this.f23284H = 2;
        this.f23285I = 1;
        this.f23287L = false;
        this.f23288M = false;
        this.f23289N = false;
    }

    public MBridgeBTVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23300x = 0;
        this.f23301y = 0;
        this.f23302z = 0;
        this.f23281E = 2;
        this.f23283G = false;
        this.f23284H = 2;
        this.f23285I = 1;
        this.f23287L = false;
        this.f23288M = false;
        this.f23289N = false;
    }

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView
    public void setCampaign(CampaignEx campaignEx) {
        super.setCampaign(campaignEx);
        if (campaignEx != null && campaignEx.getVideoCompleteTime() > 0) {
            this.f23294r.setBackgroundResource(C7745t.m26412a(C7535b.m25216d().m25238g(), "mbridge_reward_video_time_count_num_bg", "drawable"));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, C7717af.m26267b(C7535b.m25216d().m25238g(), 30.0f));
            int m26267b = C7717af.m26267b(C7535b.m25216d().m25238g(), 5.0f);
            layoutParams.setMargins(m26267b, 0, 0, 0);
            this.f23294r.setPadding(m26267b, 0, m26267b, 0);
            this.f23294r.setLayoutParams(layoutParams);
            return;
        }
        this.f23294r.setBackgroundResource(C7745t.m26412a(C7535b.m25216d().m25238g(), "mbridge_reward_shape_progress", "drawable"));
        this.f23294r.setWidth(C7717af.m26267b(C7535b.m25216d().m25238g(), 30.0f));
    }

    public void soundOperate(int i2, int i3, String str) {
        if (this.f23140h) {
            this.f23281E = i2;
            if (i2 == 1) {
                this.f23293q.setSoundStatus(false);
                this.f23292p.closeSound();
            } else if (i2 == 2) {
                this.f23293q.setSoundStatus(true);
                this.f23292p.openSound();
            }
            if (i3 == 1) {
                this.f23293q.setVisibility(8);
            } else if (i3 == 2) {
                this.f23293q.setVisibility(0);
            }
        }
    }

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView
    public void init(Context context) {
        int findLayout = findLayout("mbridge_reward_videoview_item");
        if (findLayout > 0) {
            this.f23138f.inflate(findLayout, this);
            this.f23140h = m28100b();
            if (!this.f23140h) {
                C7712aa.m26198d(BTBaseView.TAG, "MBridgeVideoView init fail");
            }
            mo27981a();
        }
        f23276K = false;
    }

    public void onResume() {
        PlayerView playerView = this.f23292p;
        if (playerView != null) {
            playerView.setIsCovered(false);
            this.f23292p.setDesk(true);
            if (this.f23288M) {
                this.f23292p.start(true);
            }
        }
    }

    public void onPause() {
        PlayerView playerView = this.f23292p;
        if (playerView != null) {
            boolean isPlayIng = playerView.isPlayIng();
            this.f23288M = isPlayIng;
            this.f23292p.setIsBTVideoPlaying(isPlayIng);
            this.f23292p.onPause();
        }
    }

    public void onStop() {
        PlayerView playerView = this.f23292p;
        if (playerView != null) {
            playerView.setIsCovered(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        View rootView;
        super.onAttachedToWindow();
        if (!this.f23289N) {
            this.f23284H = C8221c.m27912a().m27953e(this.f23135c);
        }
        View view = this.f23295s;
        if (view != null) {
            view.setVisibility(this.f23301y == 0 ? 8 : 0);
        }
        SoundImageView soundImageView = this.f23293q;
        if (soundImageView != null) {
            soundImageView.setVisibility(this.f23302z == 0 ? 8 : 0);
        }
        if (this.f23134b != null) {
            this.f23134b.setCampaignUnitId(this.f23135c);
            C7532b.m25161a().m25173a(this.f23135c + "_1", this.f23134b);
        }
        TextView textView = this.f23294r;
        if (textView != null) {
            textView.setVisibility(this.f23300x != 0 ? 0 : 8);
            if (this.f23294r.getVisibility() == 0 && C7532b.m25161a().m25179b()) {
                C7532b.m25161a().m25174a(this.f23135c + "_1", this.f23296t);
            }
        }
        if (this.f23277A == null || (rootView = getRootView()) == null) {
            return;
        }
        this.f23277A.removeFriendlyObstruction(rootView);
    }

    public boolean playMute() {
        try {
            PlayerView playerView = this.f23292p;
            if (playerView != null && this.f23298v != null) {
                playerView.closeSound();
                this.f23293q.setSoundStatus(false);
                this.f23281E = 1;
                try {
                    MediaEvents mediaEvents = this.f23278B;
                    if (mediaEvents != null) {
                        mediaEvents.volumeChange(0.0f);
                    }
                } catch (IllegalArgumentException e2) {
                    C7712aa.m26192a("OMSDK", e2.getMessage());
                }
                m27979a(this.f23298v, "onPlayerMute", this.f23136d);
                return true;
            }
        } catch (Exception e3) {
            C7712aa.m26198d(BTBaseView.TAG, e3.getMessage());
        }
        return false;
    }

    public int getMute() {
        return this.f23281E;
    }

    public boolean playUnMute() {
        try {
            PlayerView playerView = this.f23292p;
            if (playerView == null || this.f23298v == null) {
                return false;
            }
            playerView.openSound();
            this.f23293q.setSoundStatus(true);
            this.f23281E = 2;
            try {
                MediaEvents mediaEvents = this.f23278B;
                if (mediaEvents != null) {
                    mediaEvents.volumeChange(1.0f);
                }
            } catch (IllegalArgumentException e2) {
                C7712aa.m26192a("OMSDK", e2.getMessage());
            }
            m27979a(this.f23298v, "onUnmute", this.f23136d);
            return true;
        } catch (Exception e3) {
            C7712aa.m26198d(BTBaseView.TAG, e3.getMessage());
            return false;
        }
    }

    public void play() {
        C8251a c8251a;
        try {
            if (!this.f23289N) {
                String m28102c = m28102c();
                this.f23286J = m28102c;
                this.f23292p.initVFPData(m28102c, this.f23134b.getVideoUrlEncode(), this.f23280D);
                if (this.f23284H == 1) {
                    playMute();
                } else {
                    playUnMute();
                }
                try {
                    AdEvents adEvents = this.f23279C;
                    if (adEvents != null) {
                        adEvents.impressionOccurred();
                    }
                    if (this.f23278B != null) {
                        float duration = this.f23292p.getDuration();
                        if (duration == 0.0f && this.f23134b != null) {
                            duration = this.f23134b.getVideoLength();
                        }
                        this.f23278B.start(duration, getMute() == 2 ? 1.0f : 0.0f);
                        C7712aa.m26192a("omsdk", "play: videoEvents.start()");
                    }
                } catch (IllegalArgumentException e2) {
                    C7712aa.m26192a(BTBaseView.TAG, e2.getMessage());
                }
                if (!this.f23292p.playVideo() && (c8251a = this.f23280D) != null) {
                    c8251a.onPlayError("play video failed");
                }
                this.f23289N = true;
                return;
            }
            if (this.f23283G) {
                this.f23292p.playVideo(0);
                this.f23283G = false;
            } else {
                this.f23292p.start(false);
            }
            try {
                MediaEvents mediaEvents = this.f23278B;
                if (mediaEvents != null) {
                    mediaEvents.resume();
                    C7712aa.m26192a("omsdk", "play:  videoEvents.resume()");
                }
            } catch (IllegalArgumentException e3) {
                C7712aa.m26192a(BTBaseView.TAG, e3.getMessage());
            }
            WebView webView = this.f23298v;
            if (webView != null) {
                m27979a(webView, "onPlayerPlay", this.f23136d);
                return;
            }
            return;
        } catch (Exception e4) {
            C7712aa.m26196b(BTBaseView.TAG, e4.getMessage(), e4);
        }
        C7712aa.m26196b(BTBaseView.TAG, e4.getMessage(), e4);
    }

    public void resume() {
        try {
            PlayerView playerView = this.f23292p;
            if (playerView != null) {
                if (this.f23283G) {
                    playerView.playVideo(0);
                    this.f23283G = false;
                } else {
                    playerView.onResume();
                }
                try {
                    MediaEvents mediaEvents = this.f23278B;
                    if (mediaEvents != null) {
                        mediaEvents.resume();
                        C7712aa.m26192a("omsdk", "play:  videoEvents.resume()");
                    }
                } catch (IllegalArgumentException e2) {
                    C7712aa.m26192a(BTBaseView.TAG, e2.getMessage());
                }
                WebView webView = this.f23298v;
                if (webView != null) {
                    m27979a(webView, "onPlayerResume", this.f23136d);
                }
            }
        } catch (Exception e3) {
            C7712aa.m26198d(BTBaseView.TAG, e3.getMessage());
        }
    }

    public void pause() {
        try {
            PlayerView playerView = this.f23292p;
            if (playerView != null) {
                playerView.pause();
                MediaEvents mediaEvents = this.f23278B;
                if (mediaEvents != null) {
                    mediaEvents.pause();
                    C7712aa.m26192a("omsdk", "play:  videoEvents.pause()");
                }
                WebView webView = this.f23298v;
                if (webView != null) {
                    m27979a(webView, "onPlayerPause", this.f23136d);
                }
            }
        } catch (Exception e2) {
            C7712aa.m26196b(BTBaseView.TAG, e2.getMessage(), e2);
        }
    }

    public void stop() {
        try {
            PlayerView playerView = this.f23292p;
            if (playerView != null) {
                playerView.pause();
                this.f23292p.stop();
                this.f23283G = true;
                WebView webView = this.f23298v;
                if (webView != null) {
                    m27979a(webView, "onPlayerStop", this.f23136d);
                }
            }
        } catch (Exception e2) {
            C7712aa.m26196b(BTBaseView.TAG, e2.getMessage(), e2);
        }
    }

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView
    public void onDestory() {
        try {
            PlayerView playerView = this.f23292p;
            if (playerView != null) {
                playerView.setOnClickListener(null);
                this.f23292p.release();
                this.f23292p = null;
                C7697m.m26065a().m26083a("2000146", this.f23134b, new HashMap());
            }
            SoundImageView soundImageView = this.f23293q;
            if (soundImageView != null) {
                soundImageView.setOnClickListener(null);
            }
            View view = this.f23295s;
            if (view != null) {
                view.setOnClickListener(null);
            }
            if (this.f23298v != null) {
                this.f23298v = null;
            }
            if (this.f23277A != null) {
                this.f23277A = null;
            }
            if (this.f23278B != null) {
                this.f23278B = null;
            }
            setOnClickListener(null);
        } catch (Throwable th) {
            C7712aa.m26192a(BTBaseView.TAG, th.getMessage());
        }
    }

    /* renamed from: b */
    private boolean m28100b() {
        try {
            this.f23292p = (PlayerView) findViewById(findID("mbridge_vfpv"));
            this.f23293q = (SoundImageView) findViewById(findID("mbridge_sound_switch"));
            this.f23294r = (TextView) findViewById(findID("mbridge_tv_count"));
            this.f23295s = findViewById(findID("mbridge_rl_playing_close"));
            this.f23290O = (RelativeLayout) findViewById(findID("mbridge_top_control"));
            this.f23291P = (ProgressBar) findViewById(findID("mbridge_video_progress_bar"));
            this.f23296t = (FeedBackButton) findViewById(findID("mbridge_native_endcard_feed_btn"));
            this.f23297u = (ImageView) findViewById(findID("mbridge_iv_link"));
            this.f23292p.setIsBTVideo(true);
            return isNotNULL(this.f23292p, this.f23293q, this.f23294r, this.f23295s);
        } catch (Throwable th) {
            C7712aa.m26196b(BTBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    /* renamed from: c */
    private String m28102c() {
        String str = "";
        try {
            str = this.f23134b.getVideoUrlEncode();
            C8522a c8522a = this.f23299w;
            if (c8522a == null) {
                return str;
            }
            String m28903h = c8522a.m28903h();
            return !C7722ak.m26317a(m28903h) ? new File(m28903h).exists() ? m28903h : str : str;
        } catch (Throwable th) {
            C7712aa.m26196b(BTBaseView.TAG, th.getMessage(), th);
            return str;
        }
    }

    /* renamed from: d */
    private int m28103d() {
        try {
            C8519a m28768b = C8520b.m28756a().m28768b();
            if (m28768b == null) {
                C8520b.m28756a().m28771c();
            }
            r1 = m28768b != null ? (int) m28768b.m28751h() : 5;
            C7712aa.m26195b(BTBaseView.TAG, "MBridgeBaseView buffetTimeout:" + r1);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return r1;
    }

    @Override // com.mbridge.msdk.video.p396bt.module.BTBaseView
    /* renamed from: a */
    protected final void mo27981a() {
        super.mo27981a();
        if (this.f23140h) {
            this.f23293q.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTVideoView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    boolean isSilent = MBridgeBTVideoView.this.f23292p.isSilent();
                    if (MBridgeBTVideoView.this.f23298v != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", BTBaseView.f23131n);
                            jSONObject.put("id", MBridgeBTVideoView.this.f23136d);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(CampaignEx.JSON_NATIVE_VIDEO_MUTE, MBridgeBTVideoView.this.f23281E);
                            jSONObject.put("data", jSONObject2);
                            C7883g.m27078a().m27080a(MBridgeBTVideoView.this.f23298v, "onPlayerMuteBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                            C7712aa.m26192a("OperateViews", "onPlayerMuteBtnClicked isMute = " + isSilent + " mute = " + MBridgeBTVideoView.this.f23281E);
                        } catch (Exception e2) {
                            C8221c.m27912a().m27935a(MBridgeBTVideoView.this.f23298v, e2.getMessage());
                        }
                    }
                }
            });
            this.f23295s.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTVideoView.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeBTVideoView.this.f23298v != null) {
                        BTBaseView.m27979a(MBridgeBTVideoView.this.f23298v, "onPlayerCloseBtnClicked", MBridgeBTVideoView.this.f23136d);
                    }
                }
            });
            setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.bt.module.MBridgeBTVideoView.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBridgeBTVideoView.this.f23278B != null) {
                        MBridgeBTVideoView.this.f23278B.adUserInteraction(InteractionType.CLICK);
                    }
                    if (MBridgeBTVideoView.this.f23298v != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", BTBaseView.f23131n);
                            jSONObject.put("id", MBridgeBTVideoView.this.f23136d);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("x", String.valueOf(view.getX()));
                            jSONObject2.put("y", String.valueOf(view.getY()));
                            jSONObject.put("data", jSONObject2);
                            C7883g.m27078a().m27080a(MBridgeBTVideoView.this.f23298v, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        } catch (Exception unused) {
                            C8221c.m27912a().m27936a(MBridgeBTVideoView.this.f23298v, "onClicked", MBridgeBTVideoView.this.f23136d);
                        }
                    }
                }
            });
        }
    }

    /* renamed from: com.mbridge.msdk.video.bt.module.MBridgeBTVideoView$a */
    private static final class C8251a extends DefaultVideoPlayerStatusListener {

        /* renamed from: a */
        private MBridgeBTVideoView f23306a;

        /* renamed from: b */
        private WebView f23307b;

        /* renamed from: c */
        private MediaEvents f23308c;

        /* renamed from: d */
        private String f23309d;

        /* renamed from: e */
        private String f23310e;

        /* renamed from: f */
        private int f23311f;

        /* renamed from: g */
        private int f23312g;

        /* renamed from: h */
        private boolean f23313h;

        /* renamed from: l */
        private int f23317l;

        /* renamed from: m */
        private int f23318m;

        /* renamed from: i */
        private boolean f23314i = false;

        /* renamed from: j */
        private boolean f23315j = false;

        /* renamed from: k */
        private boolean f23316k = false;

        /* renamed from: n */
        private boolean f23319n = false;

        public C8251a(MBridgeBTVideoView mBridgeBTVideoView, WebView webView, MediaEvents mediaEvents) {
            this.f23306a = mBridgeBTVideoView;
            this.f23307b = webView;
            this.f23308c = mediaEvents;
            if (mBridgeBTVideoView != null) {
                this.f23309d = mBridgeBTVideoView.f23136d;
                this.f23310e = mBridgeBTVideoView.f23135c;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x00a9 A[Catch: Exception -> 0x00b9, TryCatch #0 {Exception -> 0x00b9, blocks: (B:15:0x002f, B:17:0x003b, B:20:0x0048, B:21:0x009d, B:23:0x00a9, B:25:0x00b3, B:31:0x0073), top: B:14:0x002f }] */
        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m28107a(int r3, int r4) {
            /*
                r2 = this;
                java.lang.String r0 = "DefaultVideoPlayerStatusListener"
                r2.f23317l = r3
                r2.f23318m = r4
                com.mbridge.msdk.foundation.tools.ac r3 = com.mbridge.msdk.foundation.tools.C7714ac.m26204a()
                java.lang.String r4 = "h_c_r_w_p_c"
                r1 = 0
                boolean r3 = r3.m26215a(r4, r1)
                if (r3 != 0) goto L15
                goto Lc5
            L15:
                int r3 = r2.f23317l
                r4 = 100
                if (r3 == r4) goto Lc5
                int r4 = r2.f23318m
                if (r4 != 0) goto Lc5
                boolean r4 = r2.f23319n
                if (r4 != 0) goto Lc5
                if (r3 == 0) goto Lc5
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r3 = r2.f23306a
                if (r3 == 0) goto Lc5
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r3.f23134b
                if (r3 != 0) goto L2f
                goto Lc5
            L2f:
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r3 = r2.f23306a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r3.f23134b     // Catch: java.lang.Exception -> Lb9
                int r3 = r3.getAdType()     // Catch: java.lang.Exception -> Lb9
                r4 = 94
                if (r3 == r4) goto L73
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r3 = r2.f23306a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r3 = r3.f23134b     // Catch: java.lang.Exception -> Lb9
                int r3 = r3.getAdType()     // Catch: java.lang.Exception -> Lb9
                r4 = 287(0x11f, float:4.02E-43)
                if (r3 != r4) goto L48
                goto L73
            L48:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb9
                r3.<init>()     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r4 = r2.f23306a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f23134b     // Catch: java.lang.Exception -> Lb9
                java.lang.String r4 = r4.getId()     // Catch: java.lang.Exception -> Lb9
                r3.append(r4)     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r4 = r2.f23306a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f23134b     // Catch: java.lang.Exception -> Lb9
                java.lang.String r4 = r4.getVideoUrlEncode()     // Catch: java.lang.Exception -> Lb9
                r3.append(r4)     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r4 = r2.f23306a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f23134b     // Catch: java.lang.Exception -> Lb9
                java.lang.String r4 = r4.getBidToken()     // Catch: java.lang.Exception -> Lb9
                r3.append(r4)     // Catch: java.lang.Exception -> Lb9
                java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> Lb9
                goto L9d
            L73:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb9
                r3.<init>()     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r4 = r2.f23306a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f23134b     // Catch: java.lang.Exception -> Lb9
                java.lang.String r4 = r4.getRequestId()     // Catch: java.lang.Exception -> Lb9
                r3.append(r4)     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r4 = r2.f23306a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f23134b     // Catch: java.lang.Exception -> Lb9
                java.lang.String r4 = r4.getId()     // Catch: java.lang.Exception -> Lb9
                r3.append(r4)     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.video.bt.module.MBridgeBTVideoView r4 = r2.f23306a     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.f23134b     // Catch: java.lang.Exception -> Lb9
                java.lang.String r4 = r4.getVideoUrlEncode()     // Catch: java.lang.Exception -> Lb9
                r3.append(r4)     // Catch: java.lang.Exception -> Lb9
                java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> Lb9
            L9d:
                com.mbridge.msdk.videocommon.download.c r4 = com.mbridge.msdk.videocommon.download.C8524c.getInstance()     // Catch: java.lang.Exception -> Lb9
                java.lang.String r1 = r2.f23310e     // Catch: java.lang.Exception -> Lb9
                com.mbridge.msdk.videocommon.download.a r3 = r4.m28919a(r1, r3)     // Catch: java.lang.Exception -> Lb9
                if (r3 == 0) goto Lc5
                r3.m28910o()     // Catch: java.lang.Exception -> Lb9
                r3 = 1
                r2.f23319n = r3     // Catch: java.lang.Exception -> Lb9
                boolean r3 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch: java.lang.Exception -> Lb9
                if (r3 == 0) goto Lc5
                java.lang.String r3 = "CDRate is : 0  and start download when player create!"
                com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r0, r3)     // Catch: java.lang.Exception -> Lb9
                goto Lc5
            Lb9:
                r3 = move-exception
                boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG
                if (r4 == 0) goto Lc5
                java.lang.String r3 = r3.getMessage()
                com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r0, r3)
            Lc5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.p396bt.module.MBridgeBTVideoView.C8251a.m28107a(int, int):void");
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayStarted(int i2) {
            super.onPlayStarted(i2);
            if (!this.f23313h) {
                this.f23306a.f23291P.setMax(i2);
                WebView webView = this.f23307b;
                if (webView != null) {
                    BTBaseView.m27979a(webView, "onPlayerPlay", this.f23309d);
                }
                this.f23313h = true;
            }
            boolean unused = MBridgeBTVideoView.f23276K = false;
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayCompleted() {
            super.onPlayCompleted();
            if (this.f23306a.f23134b == null) {
                this.f23306a.f23294r.setText("0");
            } else if (this.f23306a.f23134b.getVideoCompleteTime() > 0) {
                this.f23306a.f23294r.setText(C7745t.m26412a(C7535b.m25216d().m25238g(), "mbridge_reward_video_view_reward_time_complete", "string"));
            } else {
                this.f23306a.f23294r.setText("0");
            }
            this.f23306a.f23292p.setClickable(false);
            WebView webView = this.f23307b;
            if (webView != null) {
                BTBaseView.m27979a(webView, "onPlayerFinish", this.f23309d);
            }
            MediaEvents mediaEvents = this.f23308c;
            if (mediaEvents != null) {
                mediaEvents.complete();
                C7712aa.m26192a("omsdk", "play:  videoEvents.complete()");
            }
            this.f23311f = this.f23312g;
            boolean unused = MBridgeBTVideoView.f23276K = true;
            this.f23306a.stop();
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onPlayError(String str) {
            super.onPlayError(str);
            if (this.f23307b != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", BTBaseView.f23132o);
                    jSONObject.put("id", this.f23309d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("error", str);
                    jSONObject2.put("id", this.f23309d);
                    jSONObject.put("data", jSONObject2);
                    C7883g.m27078a().m27080a(this.f23307b, "onPlayerFailed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e2) {
                    C8221c.m27912a().m27935a(this.f23307b, e2.getMessage());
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
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.p396bt.module.MBridgeBTVideoView.C8251a.onPlayProgress(int, int):void");
        }

        @Override // com.mbridge.msdk.playercommon.DefaultVideoPlayerStatusListener, com.mbridge.msdk.playercommon.VideoPlayerStatusListener
        public final void onBufferingStart(String str) {
            try {
                super.onBufferingStart(str);
                MediaEvents mediaEvents = this.f23308c;
                if (mediaEvents != null) {
                    mediaEvents.bufferStart();
                }
                if ((str.equals(PlayerErrorConstant.PREPARE_TIMEOUT) || str.equals(PlayerErrorConstant.PLAYERING_TIMEOUT)) && this.f23307b != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", BTBaseView.f23131n);
                        jSONObject.put("id", this.f23309d);
                        jSONObject.put("data", new JSONObject());
                        C7883g.m27078a().m27080a(this.f23307b, "onPlayerTimeout", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e2) {
                        C8221c.m27912a().m27935a(this.f23307b, e2.getMessage());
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
                MediaEvents mediaEvents = this.f23308c;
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
        this.f23293q.setVisibility(i2 == 0 ? 4 : 0);
    }

    public void setCountDownTextViewVisable(int i2) {
        this.f23294r.setVisibility(i2 == 0 ? 4 : 0);
    }

    public void setCloseViewVisable(int i2) {
        this.f23295s.setVisibility(i2 == 0 ? 4 : 0);
    }

    public void setShowClose(int i2) {
        this.f23301y = i2;
    }

    public void setProgressBarState(int i2) {
        ProgressBar progressBar = this.f23291P;
        if (progressBar != null) {
            progressBar.setVisibility(i2 == 0 ? 8 : 0);
        }
    }

    public void setShowMute(int i2) {
        this.f23302z = i2;
    }

    public void setShowTime(int i2) {
        this.f23300x = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m28099b(int i2, int i3) {
        if (i3 != 0) {
            try {
                return C7717af.m26242a(Double.valueOf(i2 / i3)) + "";
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return i3 + "";
    }

    public void setVolume(float f2, float f3) {
        PlayerView playerView = this.f23292p;
        if (playerView != null) {
            playerView.setVolume(f2, f3);
        }
    }

    public void setPlaybackParams(float f2) {
        PlayerView playerView = this.f23292p;
        if (playerView != null) {
            playerView.setPlaybackParams(f2);
        }
    }

    public void setNotchPadding(int i2, int i3, int i4, int i5) {
        if (i2 <= 0) {
            i2 = this.f23290O.getPaddingLeft();
        }
        if (i3 <= 0) {
            i3 = this.f23290O.getPaddingRight();
        }
        if (i4 <= 0) {
            i4 = this.f23290O.getPaddingTop();
        }
        if (i5 <= 0) {
            i5 = this.f23290O.getPaddingBottom();
        }
        C7712aa.m26198d(BTBaseView.TAG, "NOTCH BTVideoView " + String.format("%1s-%2s-%3s-%4s", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)));
        this.f23290O.setPadding(i2, i4, i3, i5);
    }

    public void preLoadData() {
        String str;
        int m28824r;
        if (this.f23134b.getAdType() == 94 || this.f23134b.getAdType() == 287) {
            str = this.f23134b.getRequestId() + this.f23134b.getId() + this.f23134b.getVideoUrlEncode();
        } else {
            str = this.f23134b.getId() + this.f23134b.getVideoUrlEncode() + this.f23134b.getBidToken();
        }
        C8522a m28919a = C8524c.getInstance().m28919a(this.f23135c, str);
        if (m28919a != null) {
            this.f23299w = m28919a;
        }
        this.f23282F = m28103d();
        try {
            if (this.f23134b != null && this.f23134b.isActiveOm()) {
                this.f23277A = C7312b.m23962a(getContext(), false, this.f23134b.getOmid(), this.f23134b.getRequestId(), this.f23134b.getId(), this.f23135c, "", this.f23134b.getRequestIdNotice());
            }
            AdSession adSession = this.f23277A;
            if (adSession != null) {
                PlayerView playerView = this.f23292p;
                if (playerView != null) {
                    adSession.registerAdView(playerView);
                }
                SoundImageView soundImageView = this.f23293q;
                if (soundImageView != null) {
                    this.f23277A.addFriendlyObstruction(soundImageView, FriendlyObstructionPurpose.OTHER, null);
                }
                TextView textView = this.f23294r;
                if (textView != null) {
                    this.f23277A.addFriendlyObstruction(textView, FriendlyObstructionPurpose.OTHER, null);
                }
                View view = this.f23295s;
                if (view != null) {
                    this.f23277A.addFriendlyObstruction(view, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
                }
                this.f23279C = AdEvents.createAdEvents(this.f23277A);
                this.f23278B = MediaEvents.createMediaEvents(this.f23277A);
                this.f23277A.start();
                this.f23279C.loaded(VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE));
            }
        } catch (Throwable th) {
            C7712aa.m26192a(BTBaseView.TAG, th.getMessage());
        }
        this.f23286J = m28102c();
        if (this.f23140h && !TextUtils.isEmpty(this.f23286J) && this.f23134b != null) {
            AdSession adSession2 = this.f23277A;
            if (adSession2 != null) {
                adSession2.registerAdView(this.f23292p);
                this.f23277A.addFriendlyObstruction(this.f23293q, FriendlyObstructionPurpose.OTHER, null);
                this.f23277A.addFriendlyObstruction(this.f23294r, FriendlyObstructionPurpose.OTHER, null);
                this.f23277A.addFriendlyObstruction(this.f23295s, FriendlyObstructionPurpose.VIDEO_CONTROLS, null);
            }
            C8251a c8251a = new C8251a(this, this.f23298v, this.f23278B);
            this.f23280D = c8251a;
            CampaignEx campaignEx = this.f23134b;
            if (campaignEx != null) {
                if (campaignEx.getReady_rate() != -1) {
                    m28824r = campaignEx.getReady_rate();
                } else {
                    m28824r = C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), this.f23135c, false).m28824r();
                }
            } else {
                m28824r = C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), this.f23135c, false).m28824r();
            }
            c8251a.m28107a(m28824r, C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), this.f23135c, false).m28826s());
            this.f23292p.setDesk(false);
            this.f23292p.initBufferIngParam(this.f23282F);
            soundOperate(this.f23281E, -1, null);
        }
        f23276K = false;
    }
}
