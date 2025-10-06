package sg.bigo.ads.core.mraid;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.google.android.material.badge.BadgeDrawable;
import sg.bigo.ads.C8922R;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.VideoController;
import sg.bigo.ads.common.utils.C9120e;

/* loaded from: classes4.dex */
public class MraidVideoActivity extends Activity {

    /* renamed from: a */
    private MediaView f27604a;

    /* renamed from: b */
    private VideoController f27605b;

    /* renamed from: a */
    public static void m31382a(Context context, String str) {
        Intent intent = new Intent();
        intent.setClass(context, MraidVideoActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("INTENT_VIDEO_URL", str);
        context.startActivity(intent);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("INTENT_VIDEO_URL");
        MediaView mediaView = new MediaView(this);
        this.f27604a = mediaView;
        mediaView.m29971a(stringExtra);
        this.f27605b = this.f27604a.getVideoController();
        this.f27604a.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.core.mraid.MraidVideoActivity.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (MraidVideoActivity.this.f27605b != null) {
                    if (MraidVideoActivity.this.f27605b.isPlaying()) {
                        MraidVideoActivity.this.f27605b.pause();
                    } else {
                        MraidVideoActivity.this.f27605b.play();
                    }
                }
            }
        });
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(C8922R.drawable.bigo_ad_ic_close);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.core.mraid.MraidVideoActivity.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MraidVideoActivity.this.finish();
            }
        });
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        frameLayout.addView(this.f27604a, new FrameLayout.LayoutParams(-1, -2, 17));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C9120e.m30723a(this, 25), C9120e.m30723a(this, 25), BadgeDrawable.TOP_START);
        layoutParams.leftMargin = C9120e.m30723a(this, 15);
        layoutParams.topMargin = C9120e.m30723a(this, 25);
        frameLayout.addView(imageView, layoutParams);
        setContentView(frameLayout);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        VideoController videoController = this.f27605b;
        if (videoController != null) {
            videoController.pause();
        }
        MediaView mediaView = this.f27604a;
        if (mediaView != null) {
            mediaView.m29976c();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        VideoController videoController = this.f27605b;
        if (videoController != null) {
            videoController.pause();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        VideoController videoController = this.f27605b;
        if (videoController != null) {
            videoController.play();
        }
    }
}
