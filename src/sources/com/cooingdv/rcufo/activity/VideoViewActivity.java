package com.cooingdv.rcufo.activity;

import android.app.Activity;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.VideoView;
import com.cooingdv.rcufo.C3197R;
import com.cooingdv.rcufo.libs.VideoProgressToast;
import com.cooingdv.rcufo.tools.TimeFormater;
import com.cooingdv.rcufo.utils.AppUtils;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.io.File;

/* loaded from: classes2.dex */
public class VideoViewActivity extends Activity implements View.OnClickListener, SeekBar.OnSeekBarChangeListener, View.OnTouchListener, MediaPlayer.OnCompletionListener {
    private static final int MSG_HIDE_BAR_UI = 177;
    private static final int MSG_UPDATE_PROGRESS = 178;
    private static final int MSG_VIDEO_PAUSE = 179;
    private static final int MSG_VIDEO_RESUME = 180;
    private static final long TIME_UPDATE = 200;
    private LinearLayout bottomBar;
    private boolean isFastPlay;
    private boolean isPausing;
    private boolean isPreparing;
    private ImageView ivFullscreen;
    private ImageView ivPlayOrPause;
    private float mLastMotionX;
    private float mLastMotionY;
    private int pauseTime;
    private SeekBar sbProgress;
    private int screenWidth;
    private int startX;
    private int startY;
    private int threshold;
    private RelativeLayout topBar;
    private TextView tvCurrentTime;
    private TextView tvTitle;
    private TextView tvTotalTime;
    private String videoPath;
    private VideoProgressToast videoProgressToast;
    private VideoView videoView;
    private int screenMode = 0;
    private boolean isClick = true;
    private Handler mHandler = new Handler(new Handler.Callback() { // from class: com.cooingdv.rcufo.activity.VideoViewActivity.2
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message != null) {
                switch (message.what) {
                    case 177:
                        if (VideoViewActivity.this.screenMode != 0) {
                            VideoViewActivity.this.showOrHideBar();
                            break;
                        }
                        break;
                    case 178:
                        int i2 = message.arg1;
                        if (i2 == VideoViewActivity.this.videoView.getDuration()) {
                            VideoViewActivity.this.ivPlayOrPause.setImageResource(C3197R.drawable.drawable_btn_play);
                        }
                        int round = Math.round(i2 / 1000.0f);
                        VideoViewActivity.this.sbProgress.setProgress(round);
                        VideoViewActivity.this.tvCurrentTime.setText(TimeFormater.getTimeFormatValue(round));
                        if (VideoViewActivity.this.isPlaying() && VideoViewActivity.this.mHandler != null) {
                            VideoViewActivity.this.mHandler.sendMessageDelayed(VideoViewActivity.this.mHandler.obtainMessage(178, VideoViewActivity.this.videoView.getCurrentPosition(), 0), VideoViewActivity.TIME_UPDATE);
                            break;
                        }
                        break;
                    case 179:
                        VideoViewActivity.this.ivPlayOrPause.setImageResource(C3197R.drawable.drawable_btn_play);
                        VideoViewActivity.this.videoView.requestFocus();
                        break;
                    case 180:
                        VideoViewActivity.this.ivPlayOrPause.setImageResource(C3197R.drawable.drawable_btn_pause);
                        VideoViewActivity.this.videoView.requestFocus();
                        VideoViewActivity.this.tvCurrentTime.setText(VideoViewActivity.this.getString(C3197R.string.default_time_format));
                        break;
                }
            }
            return false;
        }
    });

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C3197R.layout.activity_video_view);
        getWindow().addFlags(128);
        ImageView imageView = (ImageView) findViewById(C3197R.id.video_player_top_back_btn2);
        this.videoView = (VideoView) findViewById(C3197R.id.video_view_mp4);
        this.topBar = (RelativeLayout) findViewById(C3197R.id.video_player_top_layout2);
        this.bottomBar = (LinearLayout) findViewById(C3197R.id.video_player_bottom_bar2);
        this.tvTitle = (TextView) findViewById(C3197R.id.video_player_top_tv2);
        this.tvCurrentTime = (TextView) findViewById(C3197R.id.video_player_current_time2);
        this.tvTotalTime = (TextView) findViewById(C3197R.id.video_player_total_time2);
        this.sbProgress = (SeekBar) findViewById(C3197R.id.video_player_progress2);
        this.ivPlayOrPause = (ImageView) findViewById(C3197R.id.video_player_play_btn2);
        this.ivFullscreen = (ImageView) findViewById(C3197R.id.video_player_fullscreen_btn);
        this.videoView.setOnTouchListener(this);
        this.videoView.setOnCompletionListener(this);
        imageView.setOnClickListener(this);
        this.ivPlayOrPause.setOnClickListener(this);
        this.ivFullscreen.setOnClickListener(this);
        this.sbProgress.setOnSeekBarChangeListener(this);
        this.screenWidth = AppUtils.getScreenWidth(this);
        this.threshold = AppUtils.dip2px(this, 20.0f);
        String stringExtra = getIntent().getStringExtra("path");
        this.videoPath = stringExtra;
        playVideo(stringExtra);
        this.videoView.start();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (isPausing()) {
            onResumeVideo();
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        pauseVideo();
    }

    private void playOrPause() {
        if (isPreparing()) {
            return;
        }
        if (isPlaying()) {
            pauseVideo();
        } else if (isPausing()) {
            onResumeVideo();
        } else {
            if (TextUtils.isEmpty(this.videoPath)) {
                return;
            }
            playVideo(this.videoPath);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPlaying() {
        VideoView videoView = this.videoView;
        return videoView != null && videoView.isPlaying();
    }

    private boolean isPausing() {
        return this.videoView != null && this.isPausing;
    }

    private boolean isPreparing() {
        return this.videoView != null && this.isPreparing;
    }

    private void playVideo(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.videoView.setVideoPath(str);
        this.isPreparing = true;
        this.videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.cooingdv.rcufo.activity.VideoViewActivity.1
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                if (mediaPlayer.getVideoHeight() > mediaPlayer.getVideoWidth()) {
                    VideoViewActivity.this.setRequestedOrientation(1);
                }
                VideoViewActivity.this.videoView.start();
                VideoViewActivity.this.updatePlayingUI();
                if (VideoViewActivity.this.mHandler != null) {
                    VideoViewActivity.this.mHandler.sendMessage(VideoViewActivity.this.mHandler.obtainMessage(178, VideoViewActivity.this.videoView.getCurrentPosition(), 0));
                }
                VideoViewActivity.this.isPreparing = false;
                VideoViewActivity.this.isPausing = false;
            }
        });
    }

    private void pauseVideo() {
        if (this.videoView.isPlaying() && this.videoView.canPause()) {
            this.videoView.pause();
            this.isPausing = true;
            this.pauseTime = this.videoView.getCurrentPosition();
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.removeMessages(178);
                this.mHandler.sendEmptyMessage(179);
            }
        }
    }

    private void onResumeVideo() {
        if (isPausing()) {
            this.videoView.seekTo(this.pauseTime);
            this.videoView.start();
            this.isPausing = false;
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.sendEmptyMessage(180);
                Handler handler2 = this.mHandler;
                handler2.sendMessage(handler2.obtainMessage(178, this.videoView.getCurrentPosition(), 0));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlayingUI() {
        if (TextUtils.isEmpty(this.videoPath)) {
            return;
        }
        this.ivPlayOrPause.setImageResource(C3197R.drawable.drawable_btn_pause);
        this.videoView.requestFocus();
        this.sbProgress.setMax(this.videoView.getDuration() / 1000);
        this.sbProgress.setProgress(0);
        this.tvTitle.setText(formatTitle(this.videoPath));
        this.tvCurrentTime.setText(getString(C3197R.string.default_time_format));
        this.tvTotalTime.setText(TimeFormater.getTimeFormatValue(this.videoView.getDuration() / 1000));
    }

    private String formatTitle(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.contains(File.separator)) {
            return str;
        }
        return str.split(File.separator)[r2.length - 1];
    }

    private void showFastForwardToast(float f2) {
        int currentPosition = this.videoView.getCurrentPosition() + ((int) ((f2 / (this.screenWidth / 2)) * (this.videoView.getDuration() - this.videoView.getCurrentPosition())));
        if (currentPosition >= this.videoView.getDuration()) {
            currentPosition = this.videoView.getDuration() - 1000;
        }
        if (this.videoView.canSeekForward()) {
            this.videoView.seekTo(currentPosition);
            if (isPausing()) {
                this.pauseTime = currentPosition;
            }
            currentPosition /= 1000;
            this.sbProgress.setProgress(currentPosition);
            this.tvCurrentTime.setText(TimeFormater.getTimeFormatValue(currentPosition));
        }
        showVideoProgressToast(VideoProgressToast.FAST_FORWARD, TimeFormater.getTimeFormatValue(currentPosition));
    }

    private void showFastBackward(float f2) {
        int currentPosition = this.videoView.getCurrentPosition() - ((int) ((f2 / (this.screenWidth / 2)) * (this.videoView.getDuration() - this.videoView.getCurrentPosition())));
        if (currentPosition <= 0) {
            currentPosition = 1000;
        }
        if (this.videoView.canSeekBackward()) {
            this.videoView.seekTo(currentPosition);
            if (isPausing()) {
                this.pauseTime = currentPosition;
            }
            currentPosition /= 1000;
            this.sbProgress.setProgress(currentPosition);
            this.tvCurrentTime.setText(TimeFormater.getTimeFormatValue(currentPosition));
        }
        showVideoProgressToast(VideoProgressToast.FAST_BACKWARD, TimeFormater.getTimeFormatValue(currentPosition));
    }

    private void showVideoProgressToast(int i2, String str) {
        if (this.videoProgressToast == null) {
            this.videoProgressToast = new VideoProgressToast(this);
        }
        this.videoProgressToast.show(i2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOrHideBar() {
        if (this.topBar.getVisibility() == 0) {
            this.topBar.setVisibility(8);
        } else {
            this.topBar.setVisibility(0);
        }
        if (this.bottomBar.getVisibility() == 0) {
            this.bottomBar.setVisibility(8);
        } else {
            this.bottomBar.setVisibility(0);
        }
        if (this.topBar.getVisibility() == 0 && this.bottomBar.getVisibility() == 0) {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.removeMessages(177);
                this.mHandler.sendEmptyMessageDelayed(177, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                return;
            }
            return;
        }
        this.mHandler.removeMessages(177);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (r6 < r5) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r10, android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 197
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cooingdv.rcufo.activity.VideoViewActivity.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case C3197R.id.video_player_fullscreen_btn /* 2131362798 */:
                if (this.screenMode == 0) {
                    this.screenMode = 1;
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.videoView.getLayoutParams());
                    layoutParams.setMargins(0, 0, 0, 0);
                    layoutParams.addRule(14);
                    this.videoView.setLayoutParams(layoutParams);
                    showOrHideBar();
                    break;
                } else {
                    this.screenMode = 0;
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(this.videoView.getLayoutParams());
                    layoutParams2.setMargins(0, AppUtils.dip2px(getApplicationContext(), 48.0f), 0, AppUtils.dip2px(getApplicationContext(), 60.0f));
                    layoutParams2.addRule(14);
                    this.videoView.setLayoutParams(layoutParams2);
                    break;
                }
            case C3197R.id.video_player_play_btn2 /* 2131362799 */:
                playOrPause();
                break;
            case C3197R.id.video_player_top_back_btn2 /* 2131362801 */:
                finish();
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (isPlaying() || isPausing()) {
            int progress = seekBar.getProgress();
            int i2 = progress * 1000;
            this.videoView.seekTo(i2);
            if (isPausing()) {
                this.pauseTime = i2;
            }
            this.tvCurrentTime.setText(TimeFormater.getTimeFormatValue(progress));
            return;
        }
        this.sbProgress.setProgress(0);
        this.tvCurrentTime.setText(getString(C3197R.string.default_time_format));
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeMessages(178);
            Handler handler2 = this.mHandler;
            handler2.sendMessageDelayed(handler2.obtainMessage(178, this.videoView.getDuration(), 0), TIME_UPDATE);
        }
        this.pauseTime = 0;
        this.isPausing = true;
    }
}
