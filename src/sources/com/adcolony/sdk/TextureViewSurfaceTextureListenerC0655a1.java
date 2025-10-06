package com.adcolony.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.adcolony.sdk.C0666e0;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: com.adcolony.sdk.a1 */
/* loaded from: classes.dex */
class TextureViewSurfaceTextureListenerC0655a1 extends TextureView implements MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnSeekCompleteListener, TextureView.SurfaceTextureListener {

    /* renamed from: A */
    private boolean f226A;

    /* renamed from: B */
    private boolean f227B;

    /* renamed from: C */
    private boolean f228C;

    /* renamed from: D */
    private boolean f229D;

    /* renamed from: E */
    private String f230E;

    /* renamed from: F */
    private String f231F;

    /* renamed from: G */
    private FileInputStream f232G;

    /* renamed from: H */
    private C0675h0 f233H;

    /* renamed from: I */
    private C0659c f234I;

    /* renamed from: J */
    private Surface f235J;

    /* renamed from: K */
    private SurfaceTexture f236K;

    /* renamed from: L */
    private RectF f237L;

    /* renamed from: M */
    private j f238M;

    /* renamed from: N */
    private ProgressBar f239N;

    /* renamed from: O */
    private MediaPlayer f240O;

    /* renamed from: P */
    private C0670f1 f241P;

    /* renamed from: Q */
    private ExecutorService f242Q;

    /* renamed from: R */
    private C0675h0 f243R;

    /* renamed from: a */
    private float f244a;

    /* renamed from: b */
    private float f245b;

    /* renamed from: c */
    private float f246c;

    /* renamed from: d */
    private float f247d;

    /* renamed from: e */
    private float f248e;

    /* renamed from: f */
    private float f249f;

    /* renamed from: g */
    private int f250g;

    /* renamed from: h */
    private boolean f251h;

    /* renamed from: i */
    private Paint f252i;

    /* renamed from: j */
    private Paint f253j;

    /* renamed from: k */
    private int f254k;

    /* renamed from: l */
    private int f255l;

    /* renamed from: m */
    private int f256m;

    /* renamed from: n */
    private int f257n;

    /* renamed from: o */
    private int f258o;

    /* renamed from: p */
    private int f259p;

    /* renamed from: q */
    private int f260q;

    /* renamed from: r */
    private double f261r;

    /* renamed from: s */
    private double f262s;

    /* renamed from: t */
    private long f263t;

    /* renamed from: u */
    private boolean f264u;

    /* renamed from: v */
    private boolean f265v;

    /* renamed from: w */
    private boolean f266w;

    /* renamed from: x */
    private boolean f267x;

    /* renamed from: y */
    private boolean f268y;

    /* renamed from: z */
    private boolean f269z;

    /* renamed from: com.adcolony.sdk.a1$a */
    class a implements InterfaceC0679j0 {
        a() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (TextureViewSurfaceTextureListenerC0655a1.this.m181a(c0675h0)) {
                TextureViewSurfaceTextureListenerC0655a1.this.m227i();
            }
        }
    }

    /* renamed from: com.adcolony.sdk.a1$b */
    class b implements InterfaceC0679j0 {
        b() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (TextureViewSurfaceTextureListenerC0655a1.this.m181a(c0675h0)) {
                TextureViewSurfaceTextureListenerC0655a1.this.m189c(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.a1$c */
    class c implements InterfaceC0679j0 {
        c() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (TextureViewSurfaceTextureListenerC0655a1.this.m181a(c0675h0)) {
                TextureViewSurfaceTextureListenerC0655a1.this.m191d(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.a1$d */
    class d implements InterfaceC0679j0 {
        d() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (TextureViewSurfaceTextureListenerC0655a1.this.m181a(c0675h0)) {
                TextureViewSurfaceTextureListenerC0655a1.this.m226h();
            }
        }
    }

    /* renamed from: com.adcolony.sdk.a1$e */
    class e implements InterfaceC0679j0 {
        e() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (TextureViewSurfaceTextureListenerC0655a1.this.m181a(c0675h0)) {
                TextureViewSurfaceTextureListenerC0655a1.this.m186b(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.a1$f */
    class f implements InterfaceC0679j0 {
        f() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (TextureViewSurfaceTextureListenerC0655a1.this.m181a(c0675h0)) {
                TextureViewSurfaceTextureListenerC0655a1.this.m196e(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.a1$g */
    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Thread.sleep(150L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            if (TextureViewSurfaceTextureListenerC0655a1.this.f243R != null) {
                C0670f1 m323b = C0660c0.m323b();
                C0660c0.m327b(m323b, "id", TextureViewSurfaceTextureListenerC0655a1.this.f258o);
                C0660c0.m320a(m323b, "ad_session_id", TextureViewSurfaceTextureListenerC0655a1.this.f231F);
                C0660c0.m329b(m323b, "success", true);
                TextureViewSurfaceTextureListenerC0655a1.this.f243R.m538a(m323b).m541c();
                TextureViewSurfaceTextureListenerC0655a1.this.f243R = null;
            }
        }
    }

    /* renamed from: com.adcolony.sdk.a1$h */
    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextureViewSurfaceTextureListenerC0655a1.this.f263t = 0L;
            while (!TextureViewSurfaceTextureListenerC0655a1.this.f264u && !TextureViewSurfaceTextureListenerC0655a1.this.f267x && C0653a.m161c()) {
                Context m152a = C0653a.m152a();
                if (TextureViewSurfaceTextureListenerC0655a1.this.f264u || TextureViewSurfaceTextureListenerC0655a1.this.f269z || m152a == null || !(m152a instanceof Activity)) {
                    return;
                }
                if (TextureViewSurfaceTextureListenerC0655a1.this.f240O.isPlaying()) {
                    if (TextureViewSurfaceTextureListenerC0655a1.this.f263t == 0 && C0653a.f209d) {
                        TextureViewSurfaceTextureListenerC0655a1.this.f263t = System.currentTimeMillis();
                    }
                    TextureViewSurfaceTextureListenerC0655a1.this.f266w = true;
                    TextureViewSurfaceTextureListenerC0655a1.this.f261r = r3.f240O.getCurrentPosition() / 1000.0d;
                    TextureViewSurfaceTextureListenerC0655a1.this.f262s = r3.f240O.getDuration() / 1000.0d;
                    if (System.currentTimeMillis() - TextureViewSurfaceTextureListenerC0655a1.this.f263t > 1000 && !TextureViewSurfaceTextureListenerC0655a1.this.f228C && C0653a.f209d) {
                        if (TextureViewSurfaceTextureListenerC0655a1.this.f261r == 0.0d) {
                            new C0666e0.a().m427a("getCurrentPosition() not working, firing ").m427a("AdSession.on_error").m428a(C0666e0.f464i);
                            TextureViewSurfaceTextureListenerC0655a1.this.m199g();
                        } else {
                            TextureViewSurfaceTextureListenerC0655a1.this.f228C = true;
                        }
                    }
                    if (TextureViewSurfaceTextureListenerC0655a1.this.f227B) {
                        TextureViewSurfaceTextureListenerC0655a1.this.m224e();
                    }
                }
                if (TextureViewSurfaceTextureListenerC0655a1.this.f266w && !TextureViewSurfaceTextureListenerC0655a1.this.f264u && !TextureViewSurfaceTextureListenerC0655a1.this.f267x) {
                    C0660c0.m327b(TextureViewSurfaceTextureListenerC0655a1.this.f241P, "id", TextureViewSurfaceTextureListenerC0655a1.this.f258o);
                    C0660c0.m327b(TextureViewSurfaceTextureListenerC0655a1.this.f241P, "container_id", TextureViewSurfaceTextureListenerC0655a1.this.f234I.m281c());
                    C0660c0.m320a(TextureViewSurfaceTextureListenerC0655a1.this.f241P, "ad_session_id", TextureViewSurfaceTextureListenerC0655a1.this.f231F);
                    C0660c0.m317a(TextureViewSurfaceTextureListenerC0655a1.this.f241P, "elapsed", TextureViewSurfaceTextureListenerC0655a1.this.f261r);
                    C0660c0.m317a(TextureViewSurfaceTextureListenerC0655a1.this.f241P, IronSourceConstants.EVENTS_DURATION, TextureViewSurfaceTextureListenerC0655a1.this.f262s);
                    new C0675h0("VideoView.on_progress", TextureViewSurfaceTextureListenerC0655a1.this.f234I.m300k(), TextureViewSurfaceTextureListenerC0655a1.this.f241P).m541c();
                }
                if (TextureViewSurfaceTextureListenerC0655a1.this.f265v || ((Activity) m152a).isFinishing()) {
                    TextureViewSurfaceTextureListenerC0655a1.this.f265v = false;
                    TextureViewSurfaceTextureListenerC0655a1.this.m228j();
                    return;
                } else {
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException unused) {
                        TextureViewSurfaceTextureListenerC0655a1.this.m199g();
                        new C0666e0.a().m427a("InterruptedException in ADCVideoView's update thread.").m428a(C0666e0.f463h);
                    }
                }
            }
            if (TextureViewSurfaceTextureListenerC0655a1.this.f265v) {
                TextureViewSurfaceTextureListenerC0655a1.this.m228j();
            }
        }
    }

    /* renamed from: com.adcolony.sdk.a1$i */
    class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f278a;

        i(Context context) {
            this.f278a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextureViewSurfaceTextureListenerC0655a1.this.f238M = TextureViewSurfaceTextureListenerC0655a1.this.new j(this.f278a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (TextureViewSurfaceTextureListenerC0655a1.this.f246c * 4.0f), (int) (TextureViewSurfaceTextureListenerC0655a1.this.f246c * 4.0f));
            layoutParams.setMargins(0, TextureViewSurfaceTextureListenerC0655a1.this.f234I.m278b() - ((int) (TextureViewSurfaceTextureListenerC0655a1.this.f246c * 4.0f)), 0, 0);
            layoutParams.gravity = 0;
            TextureViewSurfaceTextureListenerC0655a1.this.f234I.addView(TextureViewSurfaceTextureListenerC0655a1.this.f238M, layoutParams);
        }
    }

    /* renamed from: com.adcolony.sdk.a1$j */
    private class j extends View {
        j(Context context) {
            super(context);
            setWillNotDraw(false);
            try {
                j.class.getMethod("setLayerType", Integer.TYPE, Paint.class).invoke(this, 1, null);
            } catch (Exception unused) {
            }
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            canvas.drawArc(TextureViewSurfaceTextureListenerC0655a1.this.f237L, 270.0f, TextureViewSurfaceTextureListenerC0655a1.this.f247d, false, TextureViewSurfaceTextureListenerC0655a1.this.f252i);
            canvas.drawText("" + TextureViewSurfaceTextureListenerC0655a1.this.f250g, TextureViewSurfaceTextureListenerC0655a1.this.f237L.centerX(), (float) (TextureViewSurfaceTextureListenerC0655a1.this.f237L.centerY() + (TextureViewSurfaceTextureListenerC0655a1.this.f253j.getFontMetrics().bottom * 1.35d)), TextureViewSurfaceTextureListenerC0655a1.this.f253j);
            invalidate();
        }
    }

    TextureViewSurfaceTextureListenerC0655a1(Context context, C0675h0 c0675h0, int i2, C0659c c0659c) {
        super(context);
        this.f251h = true;
        this.f252i = new Paint();
        this.f253j = new Paint(1);
        this.f237L = new RectF();
        this.f241P = C0660c0.m323b();
        this.f242Q = Executors.newSingleThreadExecutor();
        this.f234I = c0659c;
        this.f233H = c0675h0;
        this.f258o = i2;
        setSurfaceTextureListener(this);
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        this.f264u = true;
        this.f261r = this.f262s;
        C0660c0.m327b(this.f241P, "id", this.f258o);
        C0660c0.m327b(this.f241P, "container_id", this.f234I.m281c());
        C0660c0.m320a(this.f241P, "ad_session_id", this.f231F);
        C0660c0.m317a(this.f241P, "elapsed", this.f261r);
        C0660c0.m317a(this.f241P, IronSourceConstants.EVENTS_DURATION, this.f262s);
        new C0675h0("VideoView.on_progress", this.f234I.m300k(), this.f241P).m541c();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
        m199g();
        new C0666e0.a().m427a("MediaPlayer error: " + i2 + "," + i3).m428a(C0666e0.f463h);
        return true;
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        m205l();
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        this.f268y = true;
        if (this.f229D) {
            this.f234I.removeView(this.f239N);
        }
        if (this.f226A) {
            this.f259p = mediaPlayer.getVideoWidth();
            this.f260q = mediaPlayer.getVideoHeight();
            m205l();
            new C0666e0.a().m427a("MediaPlayer getVideoWidth = ").m425a(mediaPlayer.getVideoWidth()).m428a(C0666e0.f460e);
            new C0666e0.a().m427a("MediaPlayer getVideoHeight = ").m425a(mediaPlayer.getVideoHeight()).m428a(C0666e0.f460e);
        }
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m327b(m323b, "id", this.f258o);
        C0660c0.m327b(m323b, "container_id", this.f234I.m281c());
        C0660c0.m320a(m323b, "ad_session_id", this.f231F);
        new C0675h0("VideoView.on_ready", this.f234I.m300k(), m323b).m541c();
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
        ExecutorService executorService = this.f242Q;
        if (executorService == null || executorService.isShutdown()) {
            return;
        }
        try {
            this.f242Q.submit(new g());
        } catch (RejectedExecutionException unused) {
            m199g();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        if (surfaceTexture == null || this.f269z) {
            new C0666e0.a().m427a("Null texture provided by system's onSurfaceTextureAvailable or ").m427a("MediaPlayer has been destroyed.").m428a(C0666e0.f464i);
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        this.f235J = surface;
        try {
            this.f240O.setSurface(surface);
        } catch (IllegalStateException unused) {
            new C0666e0.a().m427a("IllegalStateException thrown when calling MediaPlayer.setSurface()").m428a(C0666e0.f463h);
            m199g();
        }
        this.f236K = surfaceTexture;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f236K = surfaceTexture;
        if (!this.f269z) {
            return false;
        }
        surfaceTexture.release();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        this.f236K = surfaceTexture;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f236K = surfaceTexture;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C0680k m159b = C0653a.m159b();
        C0662d m647c = m159b.m647c();
        int action = motionEvent.getAction() & 255;
        if (action != 0 && action != 1 && action != 3 && action != 2 && action != 5 && action != 6) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m327b(m323b, "view_id", this.f258o);
        C0660c0.m320a(m323b, "ad_session_id", this.f231F);
        C0660c0.m327b(m323b, "container_x", this.f254k + x);
        C0660c0.m327b(m323b, "container_y", this.f255l + y);
        C0660c0.m327b(m323b, "view_x", x);
        C0660c0.m327b(m323b, "view_y", y);
        C0660c0.m327b(m323b, "id", this.f234I.m281c());
        if (action == 0) {
            new C0675h0("AdContainer.on_touch_began", this.f234I.m300k(), m323b).m541c();
        } else if (action == 1) {
            if (!this.f234I.m305p()) {
                m159b.m637a(m647c.m409d().get(this.f231F));
            }
            new C0675h0("AdContainer.on_touch_ended", this.f234I.m300k(), m323b).m541c();
        } else if (action == 2) {
            new C0675h0("AdContainer.on_touch_moved", this.f234I.m300k(), m323b).m541c();
        } else if (action == 3) {
            new C0675h0("AdContainer.on_touch_cancelled", this.f234I.m300k(), m323b).m541c();
        } else if (action == 5) {
            int action2 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            C0660c0.m327b(m323b, "container_x", ((int) motionEvent.getX(action2)) + this.f254k);
            C0660c0.m327b(m323b, "container_y", ((int) motionEvent.getY(action2)) + this.f255l);
            C0660c0.m327b(m323b, "view_x", (int) motionEvent.getX(action2));
            C0660c0.m327b(m323b, "view_y", (int) motionEvent.getY(action2));
            new C0675h0("AdContainer.on_touch_began", this.f234I.m300k(), m323b).m541c();
        } else if (action == 6) {
            int action3 = (motionEvent.getAction() & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            C0660c0.m327b(m323b, "container_x", ((int) motionEvent.getX(action3)) + this.f254k);
            C0660c0.m327b(m323b, "container_y", ((int) motionEvent.getY(action3)) + this.f255l);
            C0660c0.m327b(m323b, "view_x", (int) motionEvent.getX(action3));
            C0660c0.m327b(m323b, "view_y", (int) motionEvent.getY(action3));
            if (!this.f234I.m305p()) {
                m159b.m637a(m647c.m409d().get(this.f231F));
            }
            new C0675h0("AdContainer.on_touch_ended", this.f234I.m300k(), m323b).m541c();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m199g() {
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "id", this.f231F);
        new C0675h0("AdSession.on_error", this.f234I.m300k(), m323b).m541c();
        this.f264u = true;
    }

    /* renamed from: l */
    private void m205l() {
        double min = Math.min(this.f256m / this.f259p, this.f257n / this.f260q);
        int i2 = (int) (this.f259p * min);
        int i3 = (int) (this.f260q * min);
        new C0666e0.a().m427a("setMeasuredDimension to ").m425a(i2).m427a(" by ").m425a(i3).m428a(C0666e0.f460e);
        setMeasuredDimension(i2, i3);
        if (this.f226A) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
            layoutParams.width = i2;
            layoutParams.height = i3;
            layoutParams.gravity = 17;
            layoutParams.setMargins(0, 0, 0, 0);
            setLayoutParams(layoutParams);
        }
    }

    /* renamed from: m */
    private void m208m() {
        try {
            this.f242Q.submit(new h());
        } catch (RejectedExecutionException unused) {
            m199g();
        }
    }

    /* renamed from: h */
    boolean m226h() {
        if (!this.f268y) {
            new C0666e0.a().m427a("ADCVideoView pause() called while MediaPlayer is not prepared.").m428a(C0666e0.f462g);
            return false;
        }
        if (!this.f266w) {
            return false;
        }
        this.f240O.getCurrentPosition();
        this.f262s = this.f240O.getDuration();
        this.f240O.pause();
        this.f267x = true;
        return true;
    }

    /* renamed from: i */
    boolean m227i() {
        if (!this.f268y) {
            return false;
        }
        if (!this.f267x && C0653a.f209d) {
            this.f240O.start();
            m208m();
        } else if (!this.f264u && C0653a.f209d) {
            this.f240O.start();
            this.f267x = false;
            if (!this.f242Q.isShutdown()) {
                m208m();
            }
            j jVar = this.f238M;
            if (jVar != null) {
                jVar.invalidate();
            }
        }
        setWillNotDraw(false);
        return true;
    }

    /* renamed from: j */
    void m228j() {
        new C0666e0.a().m427a("MediaPlayer stopped and released.").m428a(C0666e0.f460e);
        try {
            if (!this.f264u && this.f268y && this.f240O.isPlaying()) {
                this.f240O.stop();
            }
        } catch (IllegalStateException unused) {
            new C0666e0.a().m427a("Caught IllegalStateException when calling stop on MediaPlayer").m428a(C0666e0.f462g);
        }
        ProgressBar progressBar = this.f239N;
        if (progressBar != null) {
            this.f234I.removeView(progressBar);
        }
        this.f264u = true;
        this.f268y = false;
        this.f240O.release();
    }

    /* renamed from: k */
    void m229k() {
        this.f265v = true;
    }

    /* renamed from: d */
    void m223d() {
        Context m152a;
        C0670f1 m537a = this.f233H.m537a();
        this.f231F = C0660c0.m337h(m537a, "ad_session_id");
        this.f254k = C0660c0.m333d(m537a, "x");
        this.f255l = C0660c0.m333d(m537a, "y");
        this.f256m = C0660c0.m333d(m537a, "width");
        this.f257n = C0660c0.m333d(m537a, "height");
        this.f227B = C0660c0.m326b(m537a, "enable_timer");
        this.f229D = C0660c0.m326b(m537a, "enable_progress");
        this.f230E = C0660c0.m337h(m537a, "filepath");
        this.f259p = C0660c0.m333d(m537a, "video_width");
        this.f260q = C0660c0.m333d(m537a, "video_height");
        this.f249f = C0653a.m159b().m663n().m846s();
        new C0666e0.a().m427a("Original video dimensions = ").m425a(this.f259p).m427a("x").m425a(this.f260q).m428a(C0666e0.f458c);
        setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f256m, this.f257n);
        layoutParams.setMargins(this.f254k, this.f255l, 0, 0);
        layoutParams.gravity = 0;
        this.f234I.addView(this, layoutParams);
        if (this.f229D && (m152a = C0653a.m152a()) != null) {
            ProgressBar progressBar = new ProgressBar(m152a);
            this.f239N = progressBar;
            C0659c c0659c = this.f234I;
            int i2 = (int) (this.f249f * 100.0f);
            c0659c.addView(progressBar, new FrameLayout.LayoutParams(i2, i2, 17));
        }
        this.f240O = new MediaPlayer();
        this.f268y = false;
        try {
            if (!this.f230E.startsWith("http")) {
                FileInputStream fileInputStream = new FileInputStream(this.f230E);
                this.f232G = fileInputStream;
                this.f240O.setDataSource(fileInputStream.getFD());
            } else {
                this.f226A = true;
                this.f240O.setDataSource(this.f230E);
            }
            this.f240O.setOnErrorListener(this);
            this.f240O.setOnPreparedListener(this);
            this.f240O.setOnCompletionListener(this);
            this.f240O.prepareAsync();
        } catch (IOException e2) {
            new C0666e0.a().m427a("Failed to create/prepare MediaPlayer: ").m427a(e2.toString()).m428a(C0666e0.f463h);
            m199g();
        }
        this.f234I.m296i().add(C0653a.m153a("VideoView.play", (InterfaceC0679j0) new a(), true));
        this.f234I.m296i().add(C0653a.m153a("VideoView.set_bounds", (InterfaceC0679j0) new b(), true));
        this.f234I.m296i().add(C0653a.m153a("VideoView.set_visible", (InterfaceC0679j0) new c(), true));
        this.f234I.m296i().add(C0653a.m153a("VideoView.pause", (InterfaceC0679j0) new d(), true));
        this.f234I.m296i().add(C0653a.m153a("VideoView.seek_to_time", (InterfaceC0679j0) new e(), true));
        this.f234I.m296i().add(C0653a.m153a("VideoView.set_volume", (InterfaceC0679j0) new f(), true));
        this.f234I.m298j().add("VideoView.play");
        this.f234I.m298j().add("VideoView.set_bounds");
        this.f234I.m298j().add("VideoView.set_visible");
        this.f234I.m298j().add("VideoView.pause");
        this.f234I.m298j().add("VideoView.seek_to_time");
        this.f234I.m298j().add("VideoView.set_volume");
    }

    /* renamed from: e */
    void m224e() {
        if (this.f251h) {
            this.f248e = (float) (360.0d / this.f262s);
            this.f253j.setColor(-3355444);
            this.f253j.setShadowLayer((int) (this.f249f * 2.0f), 0.0f, 0.0f, ViewCompat.MEASURED_STATE_MASK);
            this.f253j.setTextAlign(Paint.Align.CENTER);
            this.f253j.setLinearText(true);
            this.f253j.setTextSize(this.f249f * 12.0f);
            this.f252i.setStyle(Paint.Style.STROKE);
            float f2 = this.f249f * 2.0f;
            if (f2 > 6.0f) {
                f2 = 6.0f;
            }
            if (f2 < 4.0f) {
                f2 = 4.0f;
            }
            this.f252i.setStrokeWidth(f2);
            this.f252i.setShadowLayer((int) (this.f249f * 3.0f), 0.0f, 0.0f, ViewCompat.MEASURED_STATE_MASK);
            this.f252i.setColor(-3355444);
            this.f253j.getTextBounds("0123456789", 0, 9, new Rect());
            this.f246c = r0.height();
            Context m152a = C0653a.m152a();
            if (m152a != null) {
                C0711z0.m1071b(new i(m152a));
            }
            this.f251h = false;
        }
        this.f250g = (int) (this.f262s - this.f261r);
        float f3 = this.f246c;
        float f4 = (int) f3;
        this.f244a = f4;
        float f5 = (int) (3.0f * f3);
        this.f245b = f5;
        float f6 = f3 / 2.0f;
        float f7 = f3 * 2.0f;
        this.f237L.set(f4 - f6, f5 - f7, f4 + f7, f5 + f6);
        this.f247d = (float) (this.f248e * (this.f262s - this.f261r));
    }

    /* renamed from: f */
    boolean m225f() {
        return this.f264u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m189c(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        this.f254k = C0660c0.m333d(m537a, "x");
        this.f255l = C0660c0.m333d(m537a, "y");
        this.f256m = C0660c0.m333d(m537a, "width");
        this.f257n = C0660c0.m333d(m537a, "height");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(this.f254k, this.f255l, 0, 0);
        layoutParams.width = this.f256m;
        layoutParams.height = this.f257n;
        setLayoutParams(layoutParams);
        if (!this.f227B || this.f238M == null) {
            return;
        }
        int i2 = (int) (this.f246c * 4.0f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i2);
        layoutParams2.setMargins(0, this.f234I.m278b() - ((int) (this.f246c * 4.0f)), 0, 0);
        layoutParams2.gravity = 0;
        this.f238M.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m186b(C0675h0 c0675h0) {
        if (!this.f268y) {
            return false;
        }
        if (this.f264u) {
            this.f264u = false;
        }
        this.f243R = c0675h0;
        int m333d = C0660c0.m333d(c0675h0.m537a(), "time");
        int duration = this.f240O.getDuration() / 1000;
        this.f240O.setOnSeekCompleteListener(this);
        this.f240O.seekTo(m333d * 1000);
        if (duration == m333d) {
            this.f264u = true;
        }
        return true;
    }

    /* renamed from: a */
    void m220a() {
        if (this.f236K != null) {
            this.f269z = true;
        }
        this.f242Q.shutdown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m181a(C0675h0 c0675h0) {
        C0670f1 m537a = c0675h0.m537a();
        return C0660c0.m333d(m537a, "id") == this.f258o && C0660c0.m333d(m537a, "container_id") == this.f234I.m281c() && C0660c0.m337h(m537a, "ad_session_id").equals(this.f234I.m272a());
    }

    /* renamed from: c */
    boolean m222c() {
        return this.f240O != null;
    }

    /* renamed from: b */
    MediaPlayer m221b() {
        return this.f240O;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m196e(C0675h0 c0675h0) {
        if (!this.f268y) {
            return false;
        }
        float m331c = (float) C0660c0.m331c(c0675h0.m537a(), "volume");
        AdColonyInterstitial m659j = C0653a.m159b().m659j();
        if (m659j != null) {
            m659j.m114a(((double) m331c) <= 0.0d);
        }
        this.f240O.setVolume(m331c, m331c);
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m329b(m323b, "success", true);
        c0675h0.m538a(m323b).m541c();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m191d(C0675h0 c0675h0) {
        j jVar;
        j jVar2;
        if (C0660c0.m326b(c0675h0.m537a(), "visible")) {
            setVisibility(0);
            if (!this.f227B || (jVar2 = this.f238M) == null) {
                return;
            }
            jVar2.setVisibility(0);
            return;
        }
        setVisibility(4);
        if (!this.f227B || (jVar = this.f238M) == null) {
            return;
        }
        jVar.setVisibility(4);
    }
}
