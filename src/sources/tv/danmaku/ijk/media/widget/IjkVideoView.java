package tv.danmaku.ijk.media.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.MediaController;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import tv.danmaku.ijk.media.C9349R;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import tv.danmaku.ijk.media.player.IjkTimedText;
import tv.danmaku.ijk.media.player.misc.ITrackInfo;
import tv.danmaku.ijk.media.services.MediaPlayerService;
import tv.danmaku.ijk.media.widget.IRenderView;

/* loaded from: classes4.dex */
public class IjkVideoView extends FrameLayout implements MediaController.MediaPlayerControl {
    private static final byte DATA_SIGNATURE_BYTE_1 = 105;
    private static final byte DATA_SIGNATURE_BYTE_2 = 30;
    private static final byte DATA_SIGNATURE_BYTE_3 = 90;
    private static final byte DATA_SIGNATURE_BYTE_4 = 15;
    private static final int IJK_LOG_LEVEL = 4;
    public static final int RENDER_NONE = 0;
    public static final int RENDER_SURFACE_VIEW = 1;
    public static final int RENDER_TEXTURE_VIEW = 2;
    private static final int STATE_ERROR = -1;
    private static final int STATE_IDLE = 0;
    private static final int STATE_PAUSED = 4;
    private static final int STATE_PLAYBACK_COMPLETED = 5;
    private static final int STATE_PLAYING = 3;
    private static final int STATE_PREPARED = 2;
    private static final int STATE_PREPARING = 1;
    private static final int[] s_allAspectRatio = {0, 1, 2, 4, 5};
    private String TAG;
    private byte[] _data;
    private Context mAppContext;
    private IMediaPlayer.OnBufferingUpdateListener mBufferingUpdateListener;
    private boolean mCanPause;
    private boolean mCanSeekBack;
    private boolean mCanSeekForward;
    private IMediaPlayer.OnCompletionListener mCompletionListener;
    private int mCurrentAspectRatio;
    private int mCurrentAspectRatioIndex;
    private int mCurrentBufferPercentage;
    private int mCurrentRender;
    private int mCurrentState;
    private IMediaPlayer.OnDeviceConnectedListener mDeviceConnectedListener;
    private boolean mEnableBackgroundPlay;
    private IMediaPlayer.OnErrorListener mErrorListener;
    private Map<String, String> mHeaders;
    private InfoHudViewHolder mHudViewHolder;
    private IMediaPlayer.OnInfoListener mInfoListener;
    private IMediaPlayer.OnInsertVideoListener mInsertVideoListener;
    private IMediaController mMediaController;
    private IMediaPlayer mMediaPlayer;
    private IVideoView.OnCompletionListener mOnCompletionListener;
    private IVideoView.OnDeviceConnectedListener mOnDeviceConnectedListener;
    private IVideoView.OnErrorListener mOnErrorListener;
    private IVideoView.OnInfoListener mOnInfoListener;
    private IVideoView.OnInsertVideoListener mOnInsertVideoListener;
    private IVideoView.OnPreparedListener mOnPreparedListener;
    private IVideoView.OnReceivedDataListener mOnReceivedDataListener;
    private IVideoView.OnReceivedFrameListener mOnReceivedFrameListener;
    private IVideoView.OnReceivedOriginalDataListener mOnReceivedOriginalDataListener;
    private IVideoView.OnReceivedRtcpSrDataListener mOnReceivedRtcpSrDataListener;
    private IVideoView.OnRecordVideoListener mOnRecordVideoListener;
    private IMediaPlayer.OnTimedTextListener mOnTimedTextListener;
    private IVideoView.OnTookPictureListener mOnTookPictureListener;
    private IjkMpOptions mOptions;
    private long mPrepareEndTime;
    private long mPrepareStartTime;
    IMediaPlayer.OnPreparedListener mPreparedListener;
    private IMediaPlayer.OnReceivedFrameListener mReceivedFrameListener;
    private IMediaPlayer.OnReceivedOriginalDataListener mReceivedOriginalDataListener;
    private IMediaPlayer.OnReceivedRtcpSrDataListener mReceivedRtcpSrDataListener;
    private IMediaPlayer.OnRecordVideoListener mRecordVideoListener;
    private IRenderView mRenderView;
    IRenderView.IRenderCallback mSHCallback;
    private IMediaPlayer.OnSeekCompleteListener mSeekCompleteListener;
    private long mSeekEndTime;
    private long mSeekStartTime;
    private int mSeekWhenPrepared;
    IMediaPlayer.OnVideoSizeChangedListener mSizeChangedListener;
    private int mSurfaceHeight;
    private IRenderView.ISurfaceHolder mSurfaceHolder;
    private int mSurfaceWidth;
    private int mTargetState;
    private IMediaPlayer.OnTookPictureListener mTookPictureListener;
    private Uri mUri;
    private int mVideoHeight;
    private int mVideoRotationDegree;
    private int mVideoSarDen;
    private int mVideoSarNum;
    private int mVideoWidth;
    private boolean rotation180;
    private TextView subtitleDisplay;
    private boolean vrMode;
    private boolean vrStretched;

    public interface IVideoView {

        public interface OnCompletionListener {
            void onCompletion(IjkVideoView ijkVideoView);
        }

        public interface OnDeviceConnectedListener {
            void onDeviceConnected(IjkVideoView ijkVideoView);
        }

        public interface OnErrorListener {
            boolean onError(IjkVideoView ijkVideoView, int i2, int i3);
        }

        public interface OnInfoListener {
            boolean onInfo(IjkVideoView ijkVideoView, int i2, int i3);
        }

        public interface OnInsertVideoListener {
            void onInsertVideo(IjkVideoView ijkVideoView, int i2);
        }

        public interface OnPreparedListener {
            void onPrepared(IjkVideoView ijkVideoView);
        }

        public interface OnReceivedDataListener {
            void onReceivedData(IjkVideoView ijkVideoView, byte[] bArr);
        }

        public interface OnReceivedFrameListener {
            void onReceivedFrame(IjkVideoView ijkVideoView, byte[] bArr, int i2, int i3, int i4);
        }

        public interface OnReceivedOriginalDataListener {
            void onReceivedOriginalData(IjkVideoView ijkVideoView, byte[] bArr, int i2, int i3, int i4, int i5);
        }

        public interface OnReceivedRtcpSrDataListener {
            void onReceivedRtcpSrData(IjkVideoView ijkVideoView, byte[] bArr);
        }

        public interface OnRecordVideoListener {
            void onRecordVideo(IjkVideoView ijkVideoView, int i2, String str);
        }

        public interface OnTookPictureListener {
            void onTookPicture(IjkVideoView ijkVideoView, int i2, String str);
        }

        void setOnCompletionListener(OnCompletionListener onCompletionListener);

        void setOnDeviceConnectedListener(OnDeviceConnectedListener onDeviceConnectedListener);

        void setOnErrorListener(OnErrorListener onErrorListener);

        void setOnInfoListener(OnInfoListener onInfoListener);

        void setOnInsertVideoListener(OnInsertVideoListener onInsertVideoListener);

        void setOnPreparedListener(OnPreparedListener onPreparedListener);

        void setOnReceivedDataListener(OnReceivedDataListener onReceivedDataListener);

        void setOnReceivedFrameListener(OnReceivedFrameListener onReceivedFrameListener);

        void setOnReceivedOriginalDataListener(OnReceivedOriginalDataListener onReceivedOriginalDataListener);

        void setOnReceivedRtcpSrDataListener(OnReceivedRtcpSrDataListener onReceivedRtcpSrDataListener);

        void setOnRecordVideoListener(OnRecordVideoListener onRecordVideoListener);

        void setOnTookPictureListener(OnTookPictureListener onTookPictureListener);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        return 0;
    }

    public IjkVideoView(Context context) {
        super(context);
        this.TAG = "IjkVideoView";
        this.mCurrentState = 0;
        this.mTargetState = 0;
        this.mSurfaceHolder = null;
        this.mMediaPlayer = null;
        this.mCanPause = true;
        this.mCanSeekBack = true;
        this.mCanSeekForward = true;
        this.mPrepareStartTime = 0L;
        this.mPrepareEndTime = 0L;
        this.mSeekStartTime = 0L;
        this.mSeekEndTime = 0L;
        this.mSizeChangedListener = new IMediaPlayer.OnVideoSizeChangedListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.1
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i2, int i3, int i4, int i5) {
                IjkVideoView.this.mVideoWidth = iMediaPlayer.getVideoWidth();
                IjkVideoView.this.mVideoHeight = iMediaPlayer.getVideoHeight();
                IjkVideoView.this.mVideoSarNum = iMediaPlayer.getVideoSarNum();
                IjkVideoView.this.mVideoSarDen = iMediaPlayer.getVideoSarDen();
                if (IjkVideoView.this.mVideoWidth == 0 || IjkVideoView.this.mVideoHeight == 0) {
                    return;
                }
                if (IjkVideoView.this.mRenderView != null) {
                    IjkVideoView.this.mRenderView.setVideoSize(IjkVideoView.this.mVideoWidth, IjkVideoView.this.mVideoHeight);
                    IjkVideoView.this.mRenderView.setVideoSampleAspectRatio(IjkVideoView.this.mVideoSarNum, IjkVideoView.this.mVideoSarDen);
                }
                IjkVideoView.this.requestLayout();
            }
        };
        this.mPreparedListener = new IMediaPlayer.OnPreparedListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.2
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
            public void onPrepared(IMediaPlayer iMediaPlayer) {
                IjkVideoView.this.mPrepareEndTime = System.currentTimeMillis();
                if (IjkVideoView.this.mHudViewHolder != null) {
                    IjkVideoView.this.mHudViewHolder.updateLoadCost(IjkVideoView.this.mPrepareEndTime - IjkVideoView.this.mPrepareStartTime);
                }
                IjkVideoView.this.mCurrentState = 2;
                IjkVideoView.this.rotation180 = false;
                if (IjkVideoView.this.mOnPreparedListener != null) {
                    IjkVideoView.this.mOnPreparedListener.onPrepared(IjkVideoView.this);
                }
                if (IjkVideoView.this.mMediaController != null) {
                    IjkVideoView.this.mMediaController.setEnabled(true);
                }
                IjkVideoView.this.mVideoWidth = iMediaPlayer.getVideoWidth();
                IjkVideoView.this.mVideoHeight = iMediaPlayer.getVideoHeight();
                int i2 = IjkVideoView.this.mSeekWhenPrepared;
                if (i2 != 0) {
                    IjkVideoView.this.seekTo(i2);
                }
                if (IjkVideoView.this.mVideoWidth == 0 || IjkVideoView.this.mVideoHeight == 0) {
                    if (IjkVideoView.this.mTargetState == 3) {
                        IjkVideoView.this.start();
                    }
                } else if (IjkVideoView.this.mRenderView != null) {
                    IjkVideoView.this.mRenderView.setVideoSize(IjkVideoView.this.mVideoWidth, IjkVideoView.this.mVideoHeight);
                    IjkVideoView.this.mRenderView.setVideoSampleAspectRatio(IjkVideoView.this.mVideoSarNum, IjkVideoView.this.mVideoSarDen);
                    if (!IjkVideoView.this.mRenderView.shouldWaitForResize() || (IjkVideoView.this.mSurfaceWidth == IjkVideoView.this.mVideoWidth && IjkVideoView.this.mSurfaceHeight == IjkVideoView.this.mVideoHeight)) {
                        if (IjkVideoView.this.mTargetState == 3) {
                            IjkVideoView.this.start();
                            if (IjkVideoView.this.mMediaController != null) {
                                IjkVideoView.this.mMediaController.show();
                            }
                        } else if (!IjkVideoView.this.isPlaying() && ((i2 != 0 || IjkVideoView.this.getCurrentPosition() > 0) && IjkVideoView.this.mMediaController != null)) {
                            IjkVideoView.this.mMediaController.show(0);
                        }
                    }
                }
                IjkVideoView ijkVideoView = IjkVideoView.this;
                ijkVideoView.setStretchVrMode(ijkVideoView.vrMode, IjkVideoView.this.vrStretched);
            }
        };
        this.mCompletionListener = new IMediaPlayer.OnCompletionListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.3
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
            public void onCompletion(IMediaPlayer iMediaPlayer) {
                IjkVideoView.this.mCurrentState = 5;
                IjkVideoView.this.mTargetState = 5;
                if (IjkVideoView.this.mMediaController != null) {
                    IjkVideoView.this.mMediaController.hide();
                }
                if (IjkVideoView.this.mOnCompletionListener != null) {
                    IjkVideoView.this.mOnCompletionListener.onCompletion(IjkVideoView.this);
                }
            }
        };
        this.mInfoListener = new IMediaPlayer.OnInfoListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.4
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
            public boolean onInfo(IMediaPlayer iMediaPlayer, int i2, int i3) {
                if (IjkVideoView.this.mOnInfoListener != null) {
                    IjkVideoView.this.mOnInfoListener.onInfo(IjkVideoView.this, i2, i3);
                }
                if (i2 == 3) {
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_VIDEO_RENDERING_START:");
                    return true;
                }
                if (i2 == 901) {
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_UNSUPPORTED_SUBTITLE:");
                    return true;
                }
                if (i2 == 902) {
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_SUBTITLE_TIMED_OUT:");
                    return true;
                }
                if (i2 == 10001) {
                    IjkVideoView.this.mVideoRotationDegree = i3;
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_VIDEO_ROTATION_CHANGED: " + i3);
                    if (IjkVideoView.this.mRenderView == null) {
                        return true;
                    }
                    IjkVideoView.this.mRenderView.setVideoRotation(i3);
                    return true;
                }
                if (i2 != 10002) {
                    switch (i2) {
                        case 700:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_VIDEO_TRACK_LAGGING:");
                            break;
                        case 701:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_BUFFERING_START:");
                            break;
                        case 702:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_BUFFERING_END:");
                            break;
                        case 703:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_NETWORK_BANDWIDTH: " + i3);
                            break;
                        default:
                            switch (i2) {
                                case 800:
                                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_BAD_INTERLEAVING:");
                                    break;
                                case IMediaPlayer.MEDIA_INFO_NOT_SEEKABLE /* 801 */:
                                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_NOT_SEEKABLE:");
                                    break;
                                case IMediaPlayer.MEDIA_INFO_METADATA_UPDATE /* 802 */:
                                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_METADATA_UPDATE:");
                                    break;
                            }
                    }
                    return true;
                }
                Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_AUDIO_RENDERING_START:");
                return true;
            }
        };
        this.mErrorListener = new IMediaPlayer.OnErrorListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.5
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
            public boolean onError(IMediaPlayer iMediaPlayer, int i2, int i3) {
                int i4;
                Log.d(IjkVideoView.this.TAG, "Error: " + i2 + "," + i3);
                IjkVideoView.this.mCurrentState = -1;
                IjkVideoView.this.mTargetState = -1;
                if (IjkVideoView.this.mMediaController != null) {
                    IjkVideoView.this.mMediaController.hide();
                }
                if ((IjkVideoView.this.mOnErrorListener == null || !IjkVideoView.this.mOnErrorListener.onError(IjkVideoView.this, i2, i3)) && IjkVideoView.this.getWindowToken() != null) {
                    IjkVideoView.this.mAppContext.getResources();
                    if (i2 == 200) {
                        i4 = C9349R.string.VideoView_error_text_invalid_progressive_playback;
                    } else {
                        i4 = C9349R.string.VideoView_error_text_unknown;
                    }
                    new AlertDialog.Builder(IjkVideoView.this.getContext()).setMessage(i4).setPositiveButton(C9349R.string.VideoView_error_button, new DialogInterface.OnClickListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.5.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i5) {
                            if (IjkVideoView.this.mOnCompletionListener != null) {
                                IjkVideoView.this.mOnCompletionListener.onCompletion(IjkVideoView.this);
                            }
                        }
                    }).setCancelable(false).show();
                }
                return true;
            }
        };
        this.mBufferingUpdateListener = new IMediaPlayer.OnBufferingUpdateListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.6
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i2) {
                IjkVideoView.this.mCurrentBufferPercentage = i2;
            }
        };
        this.mSeekCompleteListener = new IMediaPlayer.OnSeekCompleteListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.7
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
            public void onSeekComplete(IMediaPlayer iMediaPlayer) {
                IjkVideoView.this.mSeekEndTime = System.currentTimeMillis();
                if (IjkVideoView.this.mHudViewHolder != null) {
                    IjkVideoView.this.mHudViewHolder.updateSeekCost(IjkVideoView.this.mSeekEndTime - IjkVideoView.this.mSeekStartTime);
                }
            }
        };
        this.mOnTimedTextListener = new IMediaPlayer.OnTimedTextListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.8
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnTimedTextListener
            public void onTimedText(IMediaPlayer iMediaPlayer, IjkTimedText ijkTimedText) {
                if (ijkTimedText != null) {
                    IjkVideoView.this.subtitleDisplay.setText(ijkTimedText.getText());
                }
            }
        };
        this.mReceivedRtcpSrDataListener = new IMediaPlayer.OnReceivedRtcpSrDataListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.9
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnReceivedRtcpSrDataListener
            public void onReceivedRtcpSrData(IMediaPlayer iMediaPlayer, byte[] bArr) {
                if (IjkVideoView.this.mOnReceivedRtcpSrDataListener != null) {
                    IjkVideoView.this.mOnReceivedRtcpSrDataListener.onReceivedRtcpSrData(IjkVideoView.this, bArr);
                }
                if (IjkVideoView.this.mOnReceivedDataListener != null && bArr.length > 4 && bArr[0] == 105 && bArr[1] == 30 && bArr[2] == 90 && bArr[3] == 15) {
                    int i2 = (bArr[4] + 256) & 255;
                    if (i2 > 0 && bArr.length - 5 >= i2) {
                        IjkVideoView.this.mOnReceivedDataListener.onReceivedData(IjkVideoView.this, Arrays.copyOfRange(bArr, 5, i2 + 5));
                    } else if (i2 == 0) {
                        Log.d(IjkVideoView.this.TAG, "onReceivedData: empty message\n");
                    }
                }
            }
        };
        this.mTookPictureListener = new IMediaPlayer.OnTookPictureListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.10
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnTookPictureListener
            public void onTookPicture(IMediaPlayer iMediaPlayer, int i2, String str) {
                if (IjkVideoView.this.mOnTookPictureListener != null) {
                    IjkVideoView.this.mOnTookPictureListener.onTookPicture(IjkVideoView.this, i2, str);
                }
            }
        };
        this.mRecordVideoListener = new IMediaPlayer.OnRecordVideoListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.11
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnRecordVideoListener
            public void onRecordVideo(IMediaPlayer iMediaPlayer, int i2, String str) {
                if (IjkVideoView.this.mOnRecordVideoListener != null) {
                    IjkVideoView.this.mOnRecordVideoListener.onRecordVideo(IjkVideoView.this, i2, str);
                }
            }
        };
        this.mInsertVideoListener = new IMediaPlayer.OnInsertVideoListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.12
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInsertVideoListener
            public void onInsertVideo(IMediaPlayer iMediaPlayer, int i2) {
                if (IjkVideoView.this.mOnInsertVideoListener != null) {
                    IjkVideoView.this.mOnInsertVideoListener.onInsertVideo(IjkVideoView.this, i2);
                }
            }
        };
        this.mReceivedFrameListener = new IMediaPlayer.OnReceivedFrameListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.13
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnReceivedFrameListener
            public void onReceivedFrame(IMediaPlayer iMediaPlayer, byte[] bArr, int i2, int i3, int i4) {
                if (IjkVideoView.this.mOnReceivedFrameListener != null) {
                    IjkVideoView.this.mOnReceivedFrameListener.onReceivedFrame(IjkVideoView.this, bArr, i2, i3, i4);
                }
            }
        };
        this.mReceivedOriginalDataListener = new IMediaPlayer.OnReceivedOriginalDataListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.14
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnReceivedOriginalDataListener
            public void onReceivedOriginalData(IMediaPlayer iMediaPlayer, byte[] bArr, int i2, int i3, int i4, int i5) {
                if (IjkVideoView.this.mOnReceivedOriginalDataListener != null) {
                    IjkVideoView.this.mOnReceivedOriginalDataListener.onReceivedOriginalData(IjkVideoView.this, bArr, i2, i3, i4, i5);
                }
            }
        };
        this.mDeviceConnectedListener = new IMediaPlayer.OnDeviceConnectedListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.15
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnDeviceConnectedListener
            public void onDeviceConnected(IMediaPlayer iMediaPlayer) {
                if (IjkVideoView.this.mOnDeviceConnectedListener != null) {
                    IjkVideoView.this.mOnDeviceConnectedListener.onDeviceConnected(IjkVideoView.this);
                }
            }
        };
        this.mSHCallback = new IRenderView.IRenderCallback() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.16
            @Override // tv.danmaku.ijk.media.widget.IRenderView.IRenderCallback
            public void onSurfaceChanged(IRenderView.ISurfaceHolder iSurfaceHolder, int i2, int i3, int i4) {
                if (iSurfaceHolder.getRenderView() != IjkVideoView.this.mRenderView) {
                    Log.e(IjkVideoView.this.TAG, "onSurfaceChanged: unmatched render callback\n");
                    return;
                }
                IjkVideoView.this.mSurfaceWidth = i3;
                IjkVideoView.this.mSurfaceHeight = i4;
                boolean z = true;
                boolean z2 = IjkVideoView.this.mTargetState == 3;
                if (IjkVideoView.this.mRenderView.shouldWaitForResize() && (IjkVideoView.this.mVideoWidth != i3 || IjkVideoView.this.mVideoHeight != i4)) {
                    z = false;
                }
                if (IjkVideoView.this.mMediaPlayer != null && z2 && z) {
                    if (IjkVideoView.this.mSeekWhenPrepared != 0) {
                        IjkVideoView ijkVideoView = IjkVideoView.this;
                        ijkVideoView.seekTo(ijkVideoView.mSeekWhenPrepared);
                    }
                    IjkVideoView.this.start();
                }
            }

            @Override // tv.danmaku.ijk.media.widget.IRenderView.IRenderCallback
            public void onSurfaceCreated(IRenderView.ISurfaceHolder iSurfaceHolder, int i2, int i3) {
                if (iSurfaceHolder.getRenderView() != IjkVideoView.this.mRenderView) {
                    Log.e(IjkVideoView.this.TAG, "onSurfaceCreated: unmatched render callback\n");
                    return;
                }
                IjkVideoView.this.mSurfaceHolder = iSurfaceHolder;
                if (IjkVideoView.this.mMediaPlayer == null) {
                    IjkVideoView.this.openVideo();
                } else {
                    IjkVideoView ijkVideoView = IjkVideoView.this;
                    ijkVideoView.bindSurfaceHolder(ijkVideoView.mMediaPlayer, iSurfaceHolder);
                }
            }

            @Override // tv.danmaku.ijk.media.widget.IRenderView.IRenderCallback
            public void onSurfaceDestroyed(IRenderView.ISurfaceHolder iSurfaceHolder) {
                if (iSurfaceHolder.getRenderView() != IjkVideoView.this.mRenderView) {
                    Log.e(IjkVideoView.this.TAG, "onSurfaceDestroyed: unmatched render callback\n");
                } else {
                    IjkVideoView.this.mSurfaceHolder = null;
                    IjkVideoView.this.releaseWithoutStop();
                }
            }
        };
        this._data = null;
        this.mCurrentAspectRatioIndex = 0;
        this.mCurrentAspectRatio = s_allAspectRatio[0];
        this.mCurrentRender = 0;
        this.mEnableBackgroundPlay = false;
        initVideoView(context);
    }

    public IjkVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "IjkVideoView";
        this.mCurrentState = 0;
        this.mTargetState = 0;
        this.mSurfaceHolder = null;
        this.mMediaPlayer = null;
        this.mCanPause = true;
        this.mCanSeekBack = true;
        this.mCanSeekForward = true;
        this.mPrepareStartTime = 0L;
        this.mPrepareEndTime = 0L;
        this.mSeekStartTime = 0L;
        this.mSeekEndTime = 0L;
        this.mSizeChangedListener = new IMediaPlayer.OnVideoSizeChangedListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.1
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i2, int i3, int i4, int i5) {
                IjkVideoView.this.mVideoWidth = iMediaPlayer.getVideoWidth();
                IjkVideoView.this.mVideoHeight = iMediaPlayer.getVideoHeight();
                IjkVideoView.this.mVideoSarNum = iMediaPlayer.getVideoSarNum();
                IjkVideoView.this.mVideoSarDen = iMediaPlayer.getVideoSarDen();
                if (IjkVideoView.this.mVideoWidth == 0 || IjkVideoView.this.mVideoHeight == 0) {
                    return;
                }
                if (IjkVideoView.this.mRenderView != null) {
                    IjkVideoView.this.mRenderView.setVideoSize(IjkVideoView.this.mVideoWidth, IjkVideoView.this.mVideoHeight);
                    IjkVideoView.this.mRenderView.setVideoSampleAspectRatio(IjkVideoView.this.mVideoSarNum, IjkVideoView.this.mVideoSarDen);
                }
                IjkVideoView.this.requestLayout();
            }
        };
        this.mPreparedListener = new IMediaPlayer.OnPreparedListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.2
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
            public void onPrepared(IMediaPlayer iMediaPlayer) {
                IjkVideoView.this.mPrepareEndTime = System.currentTimeMillis();
                if (IjkVideoView.this.mHudViewHolder != null) {
                    IjkVideoView.this.mHudViewHolder.updateLoadCost(IjkVideoView.this.mPrepareEndTime - IjkVideoView.this.mPrepareStartTime);
                }
                IjkVideoView.this.mCurrentState = 2;
                IjkVideoView.this.rotation180 = false;
                if (IjkVideoView.this.mOnPreparedListener != null) {
                    IjkVideoView.this.mOnPreparedListener.onPrepared(IjkVideoView.this);
                }
                if (IjkVideoView.this.mMediaController != null) {
                    IjkVideoView.this.mMediaController.setEnabled(true);
                }
                IjkVideoView.this.mVideoWidth = iMediaPlayer.getVideoWidth();
                IjkVideoView.this.mVideoHeight = iMediaPlayer.getVideoHeight();
                int i2 = IjkVideoView.this.mSeekWhenPrepared;
                if (i2 != 0) {
                    IjkVideoView.this.seekTo(i2);
                }
                if (IjkVideoView.this.mVideoWidth == 0 || IjkVideoView.this.mVideoHeight == 0) {
                    if (IjkVideoView.this.mTargetState == 3) {
                        IjkVideoView.this.start();
                    }
                } else if (IjkVideoView.this.mRenderView != null) {
                    IjkVideoView.this.mRenderView.setVideoSize(IjkVideoView.this.mVideoWidth, IjkVideoView.this.mVideoHeight);
                    IjkVideoView.this.mRenderView.setVideoSampleAspectRatio(IjkVideoView.this.mVideoSarNum, IjkVideoView.this.mVideoSarDen);
                    if (!IjkVideoView.this.mRenderView.shouldWaitForResize() || (IjkVideoView.this.mSurfaceWidth == IjkVideoView.this.mVideoWidth && IjkVideoView.this.mSurfaceHeight == IjkVideoView.this.mVideoHeight)) {
                        if (IjkVideoView.this.mTargetState == 3) {
                            IjkVideoView.this.start();
                            if (IjkVideoView.this.mMediaController != null) {
                                IjkVideoView.this.mMediaController.show();
                            }
                        } else if (!IjkVideoView.this.isPlaying() && ((i2 != 0 || IjkVideoView.this.getCurrentPosition() > 0) && IjkVideoView.this.mMediaController != null)) {
                            IjkVideoView.this.mMediaController.show(0);
                        }
                    }
                }
                IjkVideoView ijkVideoView = IjkVideoView.this;
                ijkVideoView.setStretchVrMode(ijkVideoView.vrMode, IjkVideoView.this.vrStretched);
            }
        };
        this.mCompletionListener = new IMediaPlayer.OnCompletionListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.3
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
            public void onCompletion(IMediaPlayer iMediaPlayer) {
                IjkVideoView.this.mCurrentState = 5;
                IjkVideoView.this.mTargetState = 5;
                if (IjkVideoView.this.mMediaController != null) {
                    IjkVideoView.this.mMediaController.hide();
                }
                if (IjkVideoView.this.mOnCompletionListener != null) {
                    IjkVideoView.this.mOnCompletionListener.onCompletion(IjkVideoView.this);
                }
            }
        };
        this.mInfoListener = new IMediaPlayer.OnInfoListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.4
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
            public boolean onInfo(IMediaPlayer iMediaPlayer, int i2, int i3) {
                if (IjkVideoView.this.mOnInfoListener != null) {
                    IjkVideoView.this.mOnInfoListener.onInfo(IjkVideoView.this, i2, i3);
                }
                if (i2 == 3) {
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_VIDEO_RENDERING_START:");
                    return true;
                }
                if (i2 == 901) {
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_UNSUPPORTED_SUBTITLE:");
                    return true;
                }
                if (i2 == 902) {
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_SUBTITLE_TIMED_OUT:");
                    return true;
                }
                if (i2 == 10001) {
                    IjkVideoView.this.mVideoRotationDegree = i3;
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_VIDEO_ROTATION_CHANGED: " + i3);
                    if (IjkVideoView.this.mRenderView == null) {
                        return true;
                    }
                    IjkVideoView.this.mRenderView.setVideoRotation(i3);
                    return true;
                }
                if (i2 != 10002) {
                    switch (i2) {
                        case 700:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_VIDEO_TRACK_LAGGING:");
                            break;
                        case 701:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_BUFFERING_START:");
                            break;
                        case 702:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_BUFFERING_END:");
                            break;
                        case 703:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_NETWORK_BANDWIDTH: " + i3);
                            break;
                        default:
                            switch (i2) {
                                case 800:
                                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_BAD_INTERLEAVING:");
                                    break;
                                case IMediaPlayer.MEDIA_INFO_NOT_SEEKABLE /* 801 */:
                                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_NOT_SEEKABLE:");
                                    break;
                                case IMediaPlayer.MEDIA_INFO_METADATA_UPDATE /* 802 */:
                                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_METADATA_UPDATE:");
                                    break;
                            }
                    }
                    return true;
                }
                Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_AUDIO_RENDERING_START:");
                return true;
            }
        };
        this.mErrorListener = new IMediaPlayer.OnErrorListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.5
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
            public boolean onError(IMediaPlayer iMediaPlayer, int i2, int i3) {
                int i4;
                Log.d(IjkVideoView.this.TAG, "Error: " + i2 + "," + i3);
                IjkVideoView.this.mCurrentState = -1;
                IjkVideoView.this.mTargetState = -1;
                if (IjkVideoView.this.mMediaController != null) {
                    IjkVideoView.this.mMediaController.hide();
                }
                if ((IjkVideoView.this.mOnErrorListener == null || !IjkVideoView.this.mOnErrorListener.onError(IjkVideoView.this, i2, i3)) && IjkVideoView.this.getWindowToken() != null) {
                    IjkVideoView.this.mAppContext.getResources();
                    if (i2 == 200) {
                        i4 = C9349R.string.VideoView_error_text_invalid_progressive_playback;
                    } else {
                        i4 = C9349R.string.VideoView_error_text_unknown;
                    }
                    new AlertDialog.Builder(IjkVideoView.this.getContext()).setMessage(i4).setPositiveButton(C9349R.string.VideoView_error_button, new DialogInterface.OnClickListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.5.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i5) {
                            if (IjkVideoView.this.mOnCompletionListener != null) {
                                IjkVideoView.this.mOnCompletionListener.onCompletion(IjkVideoView.this);
                            }
                        }
                    }).setCancelable(false).show();
                }
                return true;
            }
        };
        this.mBufferingUpdateListener = new IMediaPlayer.OnBufferingUpdateListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.6
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i2) {
                IjkVideoView.this.mCurrentBufferPercentage = i2;
            }
        };
        this.mSeekCompleteListener = new IMediaPlayer.OnSeekCompleteListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.7
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
            public void onSeekComplete(IMediaPlayer iMediaPlayer) {
                IjkVideoView.this.mSeekEndTime = System.currentTimeMillis();
                if (IjkVideoView.this.mHudViewHolder != null) {
                    IjkVideoView.this.mHudViewHolder.updateSeekCost(IjkVideoView.this.mSeekEndTime - IjkVideoView.this.mSeekStartTime);
                }
            }
        };
        this.mOnTimedTextListener = new IMediaPlayer.OnTimedTextListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.8
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnTimedTextListener
            public void onTimedText(IMediaPlayer iMediaPlayer, IjkTimedText ijkTimedText) {
                if (ijkTimedText != null) {
                    IjkVideoView.this.subtitleDisplay.setText(ijkTimedText.getText());
                }
            }
        };
        this.mReceivedRtcpSrDataListener = new IMediaPlayer.OnReceivedRtcpSrDataListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.9
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnReceivedRtcpSrDataListener
            public void onReceivedRtcpSrData(IMediaPlayer iMediaPlayer, byte[] bArr) {
                if (IjkVideoView.this.mOnReceivedRtcpSrDataListener != null) {
                    IjkVideoView.this.mOnReceivedRtcpSrDataListener.onReceivedRtcpSrData(IjkVideoView.this, bArr);
                }
                if (IjkVideoView.this.mOnReceivedDataListener != null && bArr.length > 4 && bArr[0] == 105 && bArr[1] == 30 && bArr[2] == 90 && bArr[3] == 15) {
                    int i2 = (bArr[4] + 256) & 255;
                    if (i2 > 0 && bArr.length - 5 >= i2) {
                        IjkVideoView.this.mOnReceivedDataListener.onReceivedData(IjkVideoView.this, Arrays.copyOfRange(bArr, 5, i2 + 5));
                    } else if (i2 == 0) {
                        Log.d(IjkVideoView.this.TAG, "onReceivedData: empty message\n");
                    }
                }
            }
        };
        this.mTookPictureListener = new IMediaPlayer.OnTookPictureListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.10
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnTookPictureListener
            public void onTookPicture(IMediaPlayer iMediaPlayer, int i2, String str) {
                if (IjkVideoView.this.mOnTookPictureListener != null) {
                    IjkVideoView.this.mOnTookPictureListener.onTookPicture(IjkVideoView.this, i2, str);
                }
            }
        };
        this.mRecordVideoListener = new IMediaPlayer.OnRecordVideoListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.11
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnRecordVideoListener
            public void onRecordVideo(IMediaPlayer iMediaPlayer, int i2, String str) {
                if (IjkVideoView.this.mOnRecordVideoListener != null) {
                    IjkVideoView.this.mOnRecordVideoListener.onRecordVideo(IjkVideoView.this, i2, str);
                }
            }
        };
        this.mInsertVideoListener = new IMediaPlayer.OnInsertVideoListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.12
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInsertVideoListener
            public void onInsertVideo(IMediaPlayer iMediaPlayer, int i2) {
                if (IjkVideoView.this.mOnInsertVideoListener != null) {
                    IjkVideoView.this.mOnInsertVideoListener.onInsertVideo(IjkVideoView.this, i2);
                }
            }
        };
        this.mReceivedFrameListener = new IMediaPlayer.OnReceivedFrameListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.13
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnReceivedFrameListener
            public void onReceivedFrame(IMediaPlayer iMediaPlayer, byte[] bArr, int i2, int i3, int i4) {
                if (IjkVideoView.this.mOnReceivedFrameListener != null) {
                    IjkVideoView.this.mOnReceivedFrameListener.onReceivedFrame(IjkVideoView.this, bArr, i2, i3, i4);
                }
            }
        };
        this.mReceivedOriginalDataListener = new IMediaPlayer.OnReceivedOriginalDataListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.14
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnReceivedOriginalDataListener
            public void onReceivedOriginalData(IMediaPlayer iMediaPlayer, byte[] bArr, int i2, int i3, int i4, int i5) {
                if (IjkVideoView.this.mOnReceivedOriginalDataListener != null) {
                    IjkVideoView.this.mOnReceivedOriginalDataListener.onReceivedOriginalData(IjkVideoView.this, bArr, i2, i3, i4, i5);
                }
            }
        };
        this.mDeviceConnectedListener = new IMediaPlayer.OnDeviceConnectedListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.15
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnDeviceConnectedListener
            public void onDeviceConnected(IMediaPlayer iMediaPlayer) {
                if (IjkVideoView.this.mOnDeviceConnectedListener != null) {
                    IjkVideoView.this.mOnDeviceConnectedListener.onDeviceConnected(IjkVideoView.this);
                }
            }
        };
        this.mSHCallback = new IRenderView.IRenderCallback() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.16
            @Override // tv.danmaku.ijk.media.widget.IRenderView.IRenderCallback
            public void onSurfaceChanged(IRenderView.ISurfaceHolder iSurfaceHolder, int i2, int i3, int i4) {
                if (iSurfaceHolder.getRenderView() != IjkVideoView.this.mRenderView) {
                    Log.e(IjkVideoView.this.TAG, "onSurfaceChanged: unmatched render callback\n");
                    return;
                }
                IjkVideoView.this.mSurfaceWidth = i3;
                IjkVideoView.this.mSurfaceHeight = i4;
                boolean z = true;
                boolean z2 = IjkVideoView.this.mTargetState == 3;
                if (IjkVideoView.this.mRenderView.shouldWaitForResize() && (IjkVideoView.this.mVideoWidth != i3 || IjkVideoView.this.mVideoHeight != i4)) {
                    z = false;
                }
                if (IjkVideoView.this.mMediaPlayer != null && z2 && z) {
                    if (IjkVideoView.this.mSeekWhenPrepared != 0) {
                        IjkVideoView ijkVideoView = IjkVideoView.this;
                        ijkVideoView.seekTo(ijkVideoView.mSeekWhenPrepared);
                    }
                    IjkVideoView.this.start();
                }
            }

            @Override // tv.danmaku.ijk.media.widget.IRenderView.IRenderCallback
            public void onSurfaceCreated(IRenderView.ISurfaceHolder iSurfaceHolder, int i2, int i3) {
                if (iSurfaceHolder.getRenderView() != IjkVideoView.this.mRenderView) {
                    Log.e(IjkVideoView.this.TAG, "onSurfaceCreated: unmatched render callback\n");
                    return;
                }
                IjkVideoView.this.mSurfaceHolder = iSurfaceHolder;
                if (IjkVideoView.this.mMediaPlayer == null) {
                    IjkVideoView.this.openVideo();
                } else {
                    IjkVideoView ijkVideoView = IjkVideoView.this;
                    ijkVideoView.bindSurfaceHolder(ijkVideoView.mMediaPlayer, iSurfaceHolder);
                }
            }

            @Override // tv.danmaku.ijk.media.widget.IRenderView.IRenderCallback
            public void onSurfaceDestroyed(IRenderView.ISurfaceHolder iSurfaceHolder) {
                if (iSurfaceHolder.getRenderView() != IjkVideoView.this.mRenderView) {
                    Log.e(IjkVideoView.this.TAG, "onSurfaceDestroyed: unmatched render callback\n");
                } else {
                    IjkVideoView.this.mSurfaceHolder = null;
                    IjkVideoView.this.releaseWithoutStop();
                }
            }
        };
        this._data = null;
        this.mCurrentAspectRatioIndex = 0;
        this.mCurrentAspectRatio = s_allAspectRatio[0];
        this.mCurrentRender = 0;
        this.mEnableBackgroundPlay = false;
        initVideoView(context);
    }

    public IjkVideoView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.TAG = "IjkVideoView";
        this.mCurrentState = 0;
        this.mTargetState = 0;
        this.mSurfaceHolder = null;
        this.mMediaPlayer = null;
        this.mCanPause = true;
        this.mCanSeekBack = true;
        this.mCanSeekForward = true;
        this.mPrepareStartTime = 0L;
        this.mPrepareEndTime = 0L;
        this.mSeekStartTime = 0L;
        this.mSeekEndTime = 0L;
        this.mSizeChangedListener = new IMediaPlayer.OnVideoSizeChangedListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.1
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i22, int i3, int i4, int i5) {
                IjkVideoView.this.mVideoWidth = iMediaPlayer.getVideoWidth();
                IjkVideoView.this.mVideoHeight = iMediaPlayer.getVideoHeight();
                IjkVideoView.this.mVideoSarNum = iMediaPlayer.getVideoSarNum();
                IjkVideoView.this.mVideoSarDen = iMediaPlayer.getVideoSarDen();
                if (IjkVideoView.this.mVideoWidth == 0 || IjkVideoView.this.mVideoHeight == 0) {
                    return;
                }
                if (IjkVideoView.this.mRenderView != null) {
                    IjkVideoView.this.mRenderView.setVideoSize(IjkVideoView.this.mVideoWidth, IjkVideoView.this.mVideoHeight);
                    IjkVideoView.this.mRenderView.setVideoSampleAspectRatio(IjkVideoView.this.mVideoSarNum, IjkVideoView.this.mVideoSarDen);
                }
                IjkVideoView.this.requestLayout();
            }
        };
        this.mPreparedListener = new IMediaPlayer.OnPreparedListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.2
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
            public void onPrepared(IMediaPlayer iMediaPlayer) {
                IjkVideoView.this.mPrepareEndTime = System.currentTimeMillis();
                if (IjkVideoView.this.mHudViewHolder != null) {
                    IjkVideoView.this.mHudViewHolder.updateLoadCost(IjkVideoView.this.mPrepareEndTime - IjkVideoView.this.mPrepareStartTime);
                }
                IjkVideoView.this.mCurrentState = 2;
                IjkVideoView.this.rotation180 = false;
                if (IjkVideoView.this.mOnPreparedListener != null) {
                    IjkVideoView.this.mOnPreparedListener.onPrepared(IjkVideoView.this);
                }
                if (IjkVideoView.this.mMediaController != null) {
                    IjkVideoView.this.mMediaController.setEnabled(true);
                }
                IjkVideoView.this.mVideoWidth = iMediaPlayer.getVideoWidth();
                IjkVideoView.this.mVideoHeight = iMediaPlayer.getVideoHeight();
                int i22 = IjkVideoView.this.mSeekWhenPrepared;
                if (i22 != 0) {
                    IjkVideoView.this.seekTo(i22);
                }
                if (IjkVideoView.this.mVideoWidth == 0 || IjkVideoView.this.mVideoHeight == 0) {
                    if (IjkVideoView.this.mTargetState == 3) {
                        IjkVideoView.this.start();
                    }
                } else if (IjkVideoView.this.mRenderView != null) {
                    IjkVideoView.this.mRenderView.setVideoSize(IjkVideoView.this.mVideoWidth, IjkVideoView.this.mVideoHeight);
                    IjkVideoView.this.mRenderView.setVideoSampleAspectRatio(IjkVideoView.this.mVideoSarNum, IjkVideoView.this.mVideoSarDen);
                    if (!IjkVideoView.this.mRenderView.shouldWaitForResize() || (IjkVideoView.this.mSurfaceWidth == IjkVideoView.this.mVideoWidth && IjkVideoView.this.mSurfaceHeight == IjkVideoView.this.mVideoHeight)) {
                        if (IjkVideoView.this.mTargetState == 3) {
                            IjkVideoView.this.start();
                            if (IjkVideoView.this.mMediaController != null) {
                                IjkVideoView.this.mMediaController.show();
                            }
                        } else if (!IjkVideoView.this.isPlaying() && ((i22 != 0 || IjkVideoView.this.getCurrentPosition() > 0) && IjkVideoView.this.mMediaController != null)) {
                            IjkVideoView.this.mMediaController.show(0);
                        }
                    }
                }
                IjkVideoView ijkVideoView = IjkVideoView.this;
                ijkVideoView.setStretchVrMode(ijkVideoView.vrMode, IjkVideoView.this.vrStretched);
            }
        };
        this.mCompletionListener = new IMediaPlayer.OnCompletionListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.3
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
            public void onCompletion(IMediaPlayer iMediaPlayer) {
                IjkVideoView.this.mCurrentState = 5;
                IjkVideoView.this.mTargetState = 5;
                if (IjkVideoView.this.mMediaController != null) {
                    IjkVideoView.this.mMediaController.hide();
                }
                if (IjkVideoView.this.mOnCompletionListener != null) {
                    IjkVideoView.this.mOnCompletionListener.onCompletion(IjkVideoView.this);
                }
            }
        };
        this.mInfoListener = new IMediaPlayer.OnInfoListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.4
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
            public boolean onInfo(IMediaPlayer iMediaPlayer, int i22, int i3) {
                if (IjkVideoView.this.mOnInfoListener != null) {
                    IjkVideoView.this.mOnInfoListener.onInfo(IjkVideoView.this, i22, i3);
                }
                if (i22 == 3) {
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_VIDEO_RENDERING_START:");
                    return true;
                }
                if (i22 == 901) {
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_UNSUPPORTED_SUBTITLE:");
                    return true;
                }
                if (i22 == 902) {
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_SUBTITLE_TIMED_OUT:");
                    return true;
                }
                if (i22 == 10001) {
                    IjkVideoView.this.mVideoRotationDegree = i3;
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_VIDEO_ROTATION_CHANGED: " + i3);
                    if (IjkVideoView.this.mRenderView == null) {
                        return true;
                    }
                    IjkVideoView.this.mRenderView.setVideoRotation(i3);
                    return true;
                }
                if (i22 != 10002) {
                    switch (i22) {
                        case 700:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_VIDEO_TRACK_LAGGING:");
                            break;
                        case 701:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_BUFFERING_START:");
                            break;
                        case 702:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_BUFFERING_END:");
                            break;
                        case 703:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_NETWORK_BANDWIDTH: " + i3);
                            break;
                        default:
                            switch (i22) {
                                case 800:
                                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_BAD_INTERLEAVING:");
                                    break;
                                case IMediaPlayer.MEDIA_INFO_NOT_SEEKABLE /* 801 */:
                                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_NOT_SEEKABLE:");
                                    break;
                                case IMediaPlayer.MEDIA_INFO_METADATA_UPDATE /* 802 */:
                                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_METADATA_UPDATE:");
                                    break;
                            }
                    }
                    return true;
                }
                Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_AUDIO_RENDERING_START:");
                return true;
            }
        };
        this.mErrorListener = new IMediaPlayer.OnErrorListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.5
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
            public boolean onError(IMediaPlayer iMediaPlayer, int i22, int i3) {
                int i4;
                Log.d(IjkVideoView.this.TAG, "Error: " + i22 + "," + i3);
                IjkVideoView.this.mCurrentState = -1;
                IjkVideoView.this.mTargetState = -1;
                if (IjkVideoView.this.mMediaController != null) {
                    IjkVideoView.this.mMediaController.hide();
                }
                if ((IjkVideoView.this.mOnErrorListener == null || !IjkVideoView.this.mOnErrorListener.onError(IjkVideoView.this, i22, i3)) && IjkVideoView.this.getWindowToken() != null) {
                    IjkVideoView.this.mAppContext.getResources();
                    if (i22 == 200) {
                        i4 = C9349R.string.VideoView_error_text_invalid_progressive_playback;
                    } else {
                        i4 = C9349R.string.VideoView_error_text_unknown;
                    }
                    new AlertDialog.Builder(IjkVideoView.this.getContext()).setMessage(i4).setPositiveButton(C9349R.string.VideoView_error_button, new DialogInterface.OnClickListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.5.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i5) {
                            if (IjkVideoView.this.mOnCompletionListener != null) {
                                IjkVideoView.this.mOnCompletionListener.onCompletion(IjkVideoView.this);
                            }
                        }
                    }).setCancelable(false).show();
                }
                return true;
            }
        };
        this.mBufferingUpdateListener = new IMediaPlayer.OnBufferingUpdateListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.6
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i22) {
                IjkVideoView.this.mCurrentBufferPercentage = i22;
            }
        };
        this.mSeekCompleteListener = new IMediaPlayer.OnSeekCompleteListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.7
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
            public void onSeekComplete(IMediaPlayer iMediaPlayer) {
                IjkVideoView.this.mSeekEndTime = System.currentTimeMillis();
                if (IjkVideoView.this.mHudViewHolder != null) {
                    IjkVideoView.this.mHudViewHolder.updateSeekCost(IjkVideoView.this.mSeekEndTime - IjkVideoView.this.mSeekStartTime);
                }
            }
        };
        this.mOnTimedTextListener = new IMediaPlayer.OnTimedTextListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.8
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnTimedTextListener
            public void onTimedText(IMediaPlayer iMediaPlayer, IjkTimedText ijkTimedText) {
                if (ijkTimedText != null) {
                    IjkVideoView.this.subtitleDisplay.setText(ijkTimedText.getText());
                }
            }
        };
        this.mReceivedRtcpSrDataListener = new IMediaPlayer.OnReceivedRtcpSrDataListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.9
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnReceivedRtcpSrDataListener
            public void onReceivedRtcpSrData(IMediaPlayer iMediaPlayer, byte[] bArr) {
                if (IjkVideoView.this.mOnReceivedRtcpSrDataListener != null) {
                    IjkVideoView.this.mOnReceivedRtcpSrDataListener.onReceivedRtcpSrData(IjkVideoView.this, bArr);
                }
                if (IjkVideoView.this.mOnReceivedDataListener != null && bArr.length > 4 && bArr[0] == 105 && bArr[1] == 30 && bArr[2] == 90 && bArr[3] == 15) {
                    int i22 = (bArr[4] + 256) & 255;
                    if (i22 > 0 && bArr.length - 5 >= i22) {
                        IjkVideoView.this.mOnReceivedDataListener.onReceivedData(IjkVideoView.this, Arrays.copyOfRange(bArr, 5, i22 + 5));
                    } else if (i22 == 0) {
                        Log.d(IjkVideoView.this.TAG, "onReceivedData: empty message\n");
                    }
                }
            }
        };
        this.mTookPictureListener = new IMediaPlayer.OnTookPictureListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.10
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnTookPictureListener
            public void onTookPicture(IMediaPlayer iMediaPlayer, int i22, String str) {
                if (IjkVideoView.this.mOnTookPictureListener != null) {
                    IjkVideoView.this.mOnTookPictureListener.onTookPicture(IjkVideoView.this, i22, str);
                }
            }
        };
        this.mRecordVideoListener = new IMediaPlayer.OnRecordVideoListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.11
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnRecordVideoListener
            public void onRecordVideo(IMediaPlayer iMediaPlayer, int i22, String str) {
                if (IjkVideoView.this.mOnRecordVideoListener != null) {
                    IjkVideoView.this.mOnRecordVideoListener.onRecordVideo(IjkVideoView.this, i22, str);
                }
            }
        };
        this.mInsertVideoListener = new IMediaPlayer.OnInsertVideoListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.12
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInsertVideoListener
            public void onInsertVideo(IMediaPlayer iMediaPlayer, int i22) {
                if (IjkVideoView.this.mOnInsertVideoListener != null) {
                    IjkVideoView.this.mOnInsertVideoListener.onInsertVideo(IjkVideoView.this, i22);
                }
            }
        };
        this.mReceivedFrameListener = new IMediaPlayer.OnReceivedFrameListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.13
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnReceivedFrameListener
            public void onReceivedFrame(IMediaPlayer iMediaPlayer, byte[] bArr, int i22, int i3, int i4) {
                if (IjkVideoView.this.mOnReceivedFrameListener != null) {
                    IjkVideoView.this.mOnReceivedFrameListener.onReceivedFrame(IjkVideoView.this, bArr, i22, i3, i4);
                }
            }
        };
        this.mReceivedOriginalDataListener = new IMediaPlayer.OnReceivedOriginalDataListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.14
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnReceivedOriginalDataListener
            public void onReceivedOriginalData(IMediaPlayer iMediaPlayer, byte[] bArr, int i22, int i3, int i4, int i5) {
                if (IjkVideoView.this.mOnReceivedOriginalDataListener != null) {
                    IjkVideoView.this.mOnReceivedOriginalDataListener.onReceivedOriginalData(IjkVideoView.this, bArr, i22, i3, i4, i5);
                }
            }
        };
        this.mDeviceConnectedListener = new IMediaPlayer.OnDeviceConnectedListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.15
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnDeviceConnectedListener
            public void onDeviceConnected(IMediaPlayer iMediaPlayer) {
                if (IjkVideoView.this.mOnDeviceConnectedListener != null) {
                    IjkVideoView.this.mOnDeviceConnectedListener.onDeviceConnected(IjkVideoView.this);
                }
            }
        };
        this.mSHCallback = new IRenderView.IRenderCallback() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.16
            @Override // tv.danmaku.ijk.media.widget.IRenderView.IRenderCallback
            public void onSurfaceChanged(IRenderView.ISurfaceHolder iSurfaceHolder, int i22, int i3, int i4) {
                if (iSurfaceHolder.getRenderView() != IjkVideoView.this.mRenderView) {
                    Log.e(IjkVideoView.this.TAG, "onSurfaceChanged: unmatched render callback\n");
                    return;
                }
                IjkVideoView.this.mSurfaceWidth = i3;
                IjkVideoView.this.mSurfaceHeight = i4;
                boolean z = true;
                boolean z2 = IjkVideoView.this.mTargetState == 3;
                if (IjkVideoView.this.mRenderView.shouldWaitForResize() && (IjkVideoView.this.mVideoWidth != i3 || IjkVideoView.this.mVideoHeight != i4)) {
                    z = false;
                }
                if (IjkVideoView.this.mMediaPlayer != null && z2 && z) {
                    if (IjkVideoView.this.mSeekWhenPrepared != 0) {
                        IjkVideoView ijkVideoView = IjkVideoView.this;
                        ijkVideoView.seekTo(ijkVideoView.mSeekWhenPrepared);
                    }
                    IjkVideoView.this.start();
                }
            }

            @Override // tv.danmaku.ijk.media.widget.IRenderView.IRenderCallback
            public void onSurfaceCreated(IRenderView.ISurfaceHolder iSurfaceHolder, int i22, int i3) {
                if (iSurfaceHolder.getRenderView() != IjkVideoView.this.mRenderView) {
                    Log.e(IjkVideoView.this.TAG, "onSurfaceCreated: unmatched render callback\n");
                    return;
                }
                IjkVideoView.this.mSurfaceHolder = iSurfaceHolder;
                if (IjkVideoView.this.mMediaPlayer == null) {
                    IjkVideoView.this.openVideo();
                } else {
                    IjkVideoView ijkVideoView = IjkVideoView.this;
                    ijkVideoView.bindSurfaceHolder(ijkVideoView.mMediaPlayer, iSurfaceHolder);
                }
            }

            @Override // tv.danmaku.ijk.media.widget.IRenderView.IRenderCallback
            public void onSurfaceDestroyed(IRenderView.ISurfaceHolder iSurfaceHolder) {
                if (iSurfaceHolder.getRenderView() != IjkVideoView.this.mRenderView) {
                    Log.e(IjkVideoView.this.TAG, "onSurfaceDestroyed: unmatched render callback\n");
                } else {
                    IjkVideoView.this.mSurfaceHolder = null;
                    IjkVideoView.this.releaseWithoutStop();
                }
            }
        };
        this._data = null;
        this.mCurrentAspectRatioIndex = 0;
        this.mCurrentAspectRatio = s_allAspectRatio[0];
        this.mCurrentRender = 0;
        this.mEnableBackgroundPlay = false;
        initVideoView(context);
    }

    public IjkVideoView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.TAG = "IjkVideoView";
        this.mCurrentState = 0;
        this.mTargetState = 0;
        this.mSurfaceHolder = null;
        this.mMediaPlayer = null;
        this.mCanPause = true;
        this.mCanSeekBack = true;
        this.mCanSeekForward = true;
        this.mPrepareStartTime = 0L;
        this.mPrepareEndTime = 0L;
        this.mSeekStartTime = 0L;
        this.mSeekEndTime = 0L;
        this.mSizeChangedListener = new IMediaPlayer.OnVideoSizeChangedListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.1
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i22, int i32, int i4, int i5) {
                IjkVideoView.this.mVideoWidth = iMediaPlayer.getVideoWidth();
                IjkVideoView.this.mVideoHeight = iMediaPlayer.getVideoHeight();
                IjkVideoView.this.mVideoSarNum = iMediaPlayer.getVideoSarNum();
                IjkVideoView.this.mVideoSarDen = iMediaPlayer.getVideoSarDen();
                if (IjkVideoView.this.mVideoWidth == 0 || IjkVideoView.this.mVideoHeight == 0) {
                    return;
                }
                if (IjkVideoView.this.mRenderView != null) {
                    IjkVideoView.this.mRenderView.setVideoSize(IjkVideoView.this.mVideoWidth, IjkVideoView.this.mVideoHeight);
                    IjkVideoView.this.mRenderView.setVideoSampleAspectRatio(IjkVideoView.this.mVideoSarNum, IjkVideoView.this.mVideoSarDen);
                }
                IjkVideoView.this.requestLayout();
            }
        };
        this.mPreparedListener = new IMediaPlayer.OnPreparedListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.2
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
            public void onPrepared(IMediaPlayer iMediaPlayer) {
                IjkVideoView.this.mPrepareEndTime = System.currentTimeMillis();
                if (IjkVideoView.this.mHudViewHolder != null) {
                    IjkVideoView.this.mHudViewHolder.updateLoadCost(IjkVideoView.this.mPrepareEndTime - IjkVideoView.this.mPrepareStartTime);
                }
                IjkVideoView.this.mCurrentState = 2;
                IjkVideoView.this.rotation180 = false;
                if (IjkVideoView.this.mOnPreparedListener != null) {
                    IjkVideoView.this.mOnPreparedListener.onPrepared(IjkVideoView.this);
                }
                if (IjkVideoView.this.mMediaController != null) {
                    IjkVideoView.this.mMediaController.setEnabled(true);
                }
                IjkVideoView.this.mVideoWidth = iMediaPlayer.getVideoWidth();
                IjkVideoView.this.mVideoHeight = iMediaPlayer.getVideoHeight();
                int i22 = IjkVideoView.this.mSeekWhenPrepared;
                if (i22 != 0) {
                    IjkVideoView.this.seekTo(i22);
                }
                if (IjkVideoView.this.mVideoWidth == 0 || IjkVideoView.this.mVideoHeight == 0) {
                    if (IjkVideoView.this.mTargetState == 3) {
                        IjkVideoView.this.start();
                    }
                } else if (IjkVideoView.this.mRenderView != null) {
                    IjkVideoView.this.mRenderView.setVideoSize(IjkVideoView.this.mVideoWidth, IjkVideoView.this.mVideoHeight);
                    IjkVideoView.this.mRenderView.setVideoSampleAspectRatio(IjkVideoView.this.mVideoSarNum, IjkVideoView.this.mVideoSarDen);
                    if (!IjkVideoView.this.mRenderView.shouldWaitForResize() || (IjkVideoView.this.mSurfaceWidth == IjkVideoView.this.mVideoWidth && IjkVideoView.this.mSurfaceHeight == IjkVideoView.this.mVideoHeight)) {
                        if (IjkVideoView.this.mTargetState == 3) {
                            IjkVideoView.this.start();
                            if (IjkVideoView.this.mMediaController != null) {
                                IjkVideoView.this.mMediaController.show();
                            }
                        } else if (!IjkVideoView.this.isPlaying() && ((i22 != 0 || IjkVideoView.this.getCurrentPosition() > 0) && IjkVideoView.this.mMediaController != null)) {
                            IjkVideoView.this.mMediaController.show(0);
                        }
                    }
                }
                IjkVideoView ijkVideoView = IjkVideoView.this;
                ijkVideoView.setStretchVrMode(ijkVideoView.vrMode, IjkVideoView.this.vrStretched);
            }
        };
        this.mCompletionListener = new IMediaPlayer.OnCompletionListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.3
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
            public void onCompletion(IMediaPlayer iMediaPlayer) {
                IjkVideoView.this.mCurrentState = 5;
                IjkVideoView.this.mTargetState = 5;
                if (IjkVideoView.this.mMediaController != null) {
                    IjkVideoView.this.mMediaController.hide();
                }
                if (IjkVideoView.this.mOnCompletionListener != null) {
                    IjkVideoView.this.mOnCompletionListener.onCompletion(IjkVideoView.this);
                }
            }
        };
        this.mInfoListener = new IMediaPlayer.OnInfoListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.4
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
            public boolean onInfo(IMediaPlayer iMediaPlayer, int i22, int i32) {
                if (IjkVideoView.this.mOnInfoListener != null) {
                    IjkVideoView.this.mOnInfoListener.onInfo(IjkVideoView.this, i22, i32);
                }
                if (i22 == 3) {
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_VIDEO_RENDERING_START:");
                    return true;
                }
                if (i22 == 901) {
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_UNSUPPORTED_SUBTITLE:");
                    return true;
                }
                if (i22 == 902) {
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_SUBTITLE_TIMED_OUT:");
                    return true;
                }
                if (i22 == 10001) {
                    IjkVideoView.this.mVideoRotationDegree = i32;
                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_VIDEO_ROTATION_CHANGED: " + i32);
                    if (IjkVideoView.this.mRenderView == null) {
                        return true;
                    }
                    IjkVideoView.this.mRenderView.setVideoRotation(i32);
                    return true;
                }
                if (i22 != 10002) {
                    switch (i22) {
                        case 700:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_VIDEO_TRACK_LAGGING:");
                            break;
                        case 701:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_BUFFERING_START:");
                            break;
                        case 702:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_BUFFERING_END:");
                            break;
                        case 703:
                            Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_NETWORK_BANDWIDTH: " + i32);
                            break;
                        default:
                            switch (i22) {
                                case 800:
                                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_BAD_INTERLEAVING:");
                                    break;
                                case IMediaPlayer.MEDIA_INFO_NOT_SEEKABLE /* 801 */:
                                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_NOT_SEEKABLE:");
                                    break;
                                case IMediaPlayer.MEDIA_INFO_METADATA_UPDATE /* 802 */:
                                    Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_METADATA_UPDATE:");
                                    break;
                            }
                    }
                    return true;
                }
                Log.d(IjkVideoView.this.TAG, "MEDIA_INFO_AUDIO_RENDERING_START:");
                return true;
            }
        };
        this.mErrorListener = new IMediaPlayer.OnErrorListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.5
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
            public boolean onError(IMediaPlayer iMediaPlayer, int i22, int i32) {
                int i4;
                Log.d(IjkVideoView.this.TAG, "Error: " + i22 + "," + i32);
                IjkVideoView.this.mCurrentState = -1;
                IjkVideoView.this.mTargetState = -1;
                if (IjkVideoView.this.mMediaController != null) {
                    IjkVideoView.this.mMediaController.hide();
                }
                if ((IjkVideoView.this.mOnErrorListener == null || !IjkVideoView.this.mOnErrorListener.onError(IjkVideoView.this, i22, i32)) && IjkVideoView.this.getWindowToken() != null) {
                    IjkVideoView.this.mAppContext.getResources();
                    if (i22 == 200) {
                        i4 = C9349R.string.VideoView_error_text_invalid_progressive_playback;
                    } else {
                        i4 = C9349R.string.VideoView_error_text_unknown;
                    }
                    new AlertDialog.Builder(IjkVideoView.this.getContext()).setMessage(i4).setPositiveButton(C9349R.string.VideoView_error_button, new DialogInterface.OnClickListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.5.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i5) {
                            if (IjkVideoView.this.mOnCompletionListener != null) {
                                IjkVideoView.this.mOnCompletionListener.onCompletion(IjkVideoView.this);
                            }
                        }
                    }).setCancelable(false).show();
                }
                return true;
            }
        };
        this.mBufferingUpdateListener = new IMediaPlayer.OnBufferingUpdateListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.6
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i22) {
                IjkVideoView.this.mCurrentBufferPercentage = i22;
            }
        };
        this.mSeekCompleteListener = new IMediaPlayer.OnSeekCompleteListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.7
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
            public void onSeekComplete(IMediaPlayer iMediaPlayer) {
                IjkVideoView.this.mSeekEndTime = System.currentTimeMillis();
                if (IjkVideoView.this.mHudViewHolder != null) {
                    IjkVideoView.this.mHudViewHolder.updateSeekCost(IjkVideoView.this.mSeekEndTime - IjkVideoView.this.mSeekStartTime);
                }
            }
        };
        this.mOnTimedTextListener = new IMediaPlayer.OnTimedTextListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.8
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnTimedTextListener
            public void onTimedText(IMediaPlayer iMediaPlayer, IjkTimedText ijkTimedText) {
                if (ijkTimedText != null) {
                    IjkVideoView.this.subtitleDisplay.setText(ijkTimedText.getText());
                }
            }
        };
        this.mReceivedRtcpSrDataListener = new IMediaPlayer.OnReceivedRtcpSrDataListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.9
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnReceivedRtcpSrDataListener
            public void onReceivedRtcpSrData(IMediaPlayer iMediaPlayer, byte[] bArr) {
                if (IjkVideoView.this.mOnReceivedRtcpSrDataListener != null) {
                    IjkVideoView.this.mOnReceivedRtcpSrDataListener.onReceivedRtcpSrData(IjkVideoView.this, bArr);
                }
                if (IjkVideoView.this.mOnReceivedDataListener != null && bArr.length > 4 && bArr[0] == 105 && bArr[1] == 30 && bArr[2] == 90 && bArr[3] == 15) {
                    int i22 = (bArr[4] + 256) & 255;
                    if (i22 > 0 && bArr.length - 5 >= i22) {
                        IjkVideoView.this.mOnReceivedDataListener.onReceivedData(IjkVideoView.this, Arrays.copyOfRange(bArr, 5, i22 + 5));
                    } else if (i22 == 0) {
                        Log.d(IjkVideoView.this.TAG, "onReceivedData: empty message\n");
                    }
                }
            }
        };
        this.mTookPictureListener = new IMediaPlayer.OnTookPictureListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.10
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnTookPictureListener
            public void onTookPicture(IMediaPlayer iMediaPlayer, int i22, String str) {
                if (IjkVideoView.this.mOnTookPictureListener != null) {
                    IjkVideoView.this.mOnTookPictureListener.onTookPicture(IjkVideoView.this, i22, str);
                }
            }
        };
        this.mRecordVideoListener = new IMediaPlayer.OnRecordVideoListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.11
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnRecordVideoListener
            public void onRecordVideo(IMediaPlayer iMediaPlayer, int i22, String str) {
                if (IjkVideoView.this.mOnRecordVideoListener != null) {
                    IjkVideoView.this.mOnRecordVideoListener.onRecordVideo(IjkVideoView.this, i22, str);
                }
            }
        };
        this.mInsertVideoListener = new IMediaPlayer.OnInsertVideoListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.12
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInsertVideoListener
            public void onInsertVideo(IMediaPlayer iMediaPlayer, int i22) {
                if (IjkVideoView.this.mOnInsertVideoListener != null) {
                    IjkVideoView.this.mOnInsertVideoListener.onInsertVideo(IjkVideoView.this, i22);
                }
            }
        };
        this.mReceivedFrameListener = new IMediaPlayer.OnReceivedFrameListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.13
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnReceivedFrameListener
            public void onReceivedFrame(IMediaPlayer iMediaPlayer, byte[] bArr, int i22, int i32, int i4) {
                if (IjkVideoView.this.mOnReceivedFrameListener != null) {
                    IjkVideoView.this.mOnReceivedFrameListener.onReceivedFrame(IjkVideoView.this, bArr, i22, i32, i4);
                }
            }
        };
        this.mReceivedOriginalDataListener = new IMediaPlayer.OnReceivedOriginalDataListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.14
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnReceivedOriginalDataListener
            public void onReceivedOriginalData(IMediaPlayer iMediaPlayer, byte[] bArr, int i22, int i32, int i4, int i5) {
                if (IjkVideoView.this.mOnReceivedOriginalDataListener != null) {
                    IjkVideoView.this.mOnReceivedOriginalDataListener.onReceivedOriginalData(IjkVideoView.this, bArr, i22, i32, i4, i5);
                }
            }
        };
        this.mDeviceConnectedListener = new IMediaPlayer.OnDeviceConnectedListener() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.15
            @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnDeviceConnectedListener
            public void onDeviceConnected(IMediaPlayer iMediaPlayer) {
                if (IjkVideoView.this.mOnDeviceConnectedListener != null) {
                    IjkVideoView.this.mOnDeviceConnectedListener.onDeviceConnected(IjkVideoView.this);
                }
            }
        };
        this.mSHCallback = new IRenderView.IRenderCallback() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.16
            @Override // tv.danmaku.ijk.media.widget.IRenderView.IRenderCallback
            public void onSurfaceChanged(IRenderView.ISurfaceHolder iSurfaceHolder, int i22, int i32, int i4) {
                if (iSurfaceHolder.getRenderView() != IjkVideoView.this.mRenderView) {
                    Log.e(IjkVideoView.this.TAG, "onSurfaceChanged: unmatched render callback\n");
                    return;
                }
                IjkVideoView.this.mSurfaceWidth = i32;
                IjkVideoView.this.mSurfaceHeight = i4;
                boolean z = true;
                boolean z2 = IjkVideoView.this.mTargetState == 3;
                if (IjkVideoView.this.mRenderView.shouldWaitForResize() && (IjkVideoView.this.mVideoWidth != i32 || IjkVideoView.this.mVideoHeight != i4)) {
                    z = false;
                }
                if (IjkVideoView.this.mMediaPlayer != null && z2 && z) {
                    if (IjkVideoView.this.mSeekWhenPrepared != 0) {
                        IjkVideoView ijkVideoView = IjkVideoView.this;
                        ijkVideoView.seekTo(ijkVideoView.mSeekWhenPrepared);
                    }
                    IjkVideoView.this.start();
                }
            }

            @Override // tv.danmaku.ijk.media.widget.IRenderView.IRenderCallback
            public void onSurfaceCreated(IRenderView.ISurfaceHolder iSurfaceHolder, int i22, int i32) {
                if (iSurfaceHolder.getRenderView() != IjkVideoView.this.mRenderView) {
                    Log.e(IjkVideoView.this.TAG, "onSurfaceCreated: unmatched render callback\n");
                    return;
                }
                IjkVideoView.this.mSurfaceHolder = iSurfaceHolder;
                if (IjkVideoView.this.mMediaPlayer == null) {
                    IjkVideoView.this.openVideo();
                } else {
                    IjkVideoView ijkVideoView = IjkVideoView.this;
                    ijkVideoView.bindSurfaceHolder(ijkVideoView.mMediaPlayer, iSurfaceHolder);
                }
            }

            @Override // tv.danmaku.ijk.media.widget.IRenderView.IRenderCallback
            public void onSurfaceDestroyed(IRenderView.ISurfaceHolder iSurfaceHolder) {
                if (iSurfaceHolder.getRenderView() != IjkVideoView.this.mRenderView) {
                    Log.e(IjkVideoView.this.TAG, "onSurfaceDestroyed: unmatched render callback\n");
                } else {
                    IjkVideoView.this.mSurfaceHolder = null;
                    IjkVideoView.this.releaseWithoutStop();
                }
            }
        };
        this._data = null;
        this.mCurrentAspectRatioIndex = 0;
        this.mCurrentAspectRatio = s_allAspectRatio[0];
        this.mCurrentRender = 0;
        this.mEnableBackgroundPlay = false;
        initVideoView(context);
    }

    public void setOptions(IjkMpOptions ijkMpOptions) {
        this.mOptions = ijkMpOptions;
    }

    private void initVideoView(Context context) {
        this.mAppContext = context.getApplicationContext();
        initBackground();
        initRenders();
        this.mVideoWidth = 0;
        this.mVideoHeight = 0;
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.mCurrentState = 0;
        this.mTargetState = 0;
        TextView textView = new TextView(context);
        this.subtitleDisplay = textView;
        textView.setTextSize(24.0f);
        this.subtitleDisplay.setGravity(17);
        addView(this.subtitleDisplay, new FrameLayout.LayoutParams(-1, -2, 80));
    }

    public void setRenderView(IRenderView iRenderView) {
        int i2;
        int i3;
        if (this.mRenderView != null) {
            IMediaPlayer iMediaPlayer = this.mMediaPlayer;
            if (iMediaPlayer != null) {
                iMediaPlayer.setDisplay(null);
            }
            View view = this.mRenderView.getView();
            this.mRenderView.removeRenderCallback(this.mSHCallback);
            this.mRenderView = null;
            removeView(view);
        }
        if (iRenderView == null) {
            return;
        }
        this.mRenderView = iRenderView;
        iRenderView.setAspectRatio(this.mCurrentAspectRatio);
        int i4 = this.mVideoWidth;
        if (i4 > 0 && (i3 = this.mVideoHeight) > 0) {
            iRenderView.setVideoSize(i4, i3);
        }
        int i5 = this.mVideoSarNum;
        if (i5 > 0 && (i2 = this.mVideoSarDen) > 0) {
            iRenderView.setVideoSampleAspectRatio(i5, i2);
        }
        View view2 = this.mRenderView.getView();
        view2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        addView(view2);
        this.mRenderView.addRenderCallback(this.mSHCallback);
        this.mRenderView.setVideoRotation(this.mVideoRotationDegree);
    }

    public void setRender(int i2) {
        if (i2 == 0) {
            setRenderView(null);
            return;
        }
        if (i2 == 1) {
            setRenderView(new SurfaceRenderView(getContext()));
            return;
        }
        if (i2 == 2) {
            TextureRenderView textureRenderView = new TextureRenderView(getContext());
            if (this.mMediaPlayer != null) {
                textureRenderView.getSurfaceHolder().bindToMediaPlayer(this.mMediaPlayer);
                textureRenderView.setVideoSize(this.mMediaPlayer.getVideoWidth(), this.mMediaPlayer.getVideoHeight());
                textureRenderView.setVideoSampleAspectRatio(this.mMediaPlayer.getVideoSarNum(), this.mMediaPlayer.getVideoSarDen());
                textureRenderView.setAspectRatio(this.mCurrentAspectRatio);
            }
            setRenderView(textureRenderView);
            return;
        }
        Log.e(this.TAG, String.format(Locale.getDefault(), "invalid render %d\n", Integer.valueOf(i2)));
    }

    public void setHudView(TableLayout tableLayout) {
        this.mHudViewHolder = new InfoHudViewHolder(getContext(), tableLayout);
    }

    public void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    public void setVideoURI(Uri uri) {
        setVideoURI(uri, null);
    }

    private void setVideoURI(Uri uri, Map<String, String> map) {
        this.mUri = uri;
        this.mHeaders = map;
        this.mSeekWhenPrepared = 0;
        openVideo();
        requestLayout();
        invalidate();
    }

    public void stopPlayback() {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer != null) {
            iMediaPlayer.stop();
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
            InfoHudViewHolder infoHudViewHolder = this.mHudViewHolder;
            if (infoHudViewHolder != null) {
                infoHudViewHolder.setMediaPlayer(null);
            }
            this.mCurrentState = 0;
            this.mTargetState = 0;
            ((AudioManager) this.mAppContext.getSystemService("audio")).abandonAudioFocus(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openVideo() {
        if (this.mUri == null || this.mSurfaceHolder == null) {
            return;
        }
        release(false);
        ((AudioManager) this.mAppContext.getSystemService("audio")).requestAudioFocus(null, 3, 1);
        try {
            this.mMediaPlayer = createPlayer();
            getContext();
            this.mMediaPlayer.setOnPreparedListener(this.mPreparedListener);
            this.mMediaPlayer.setOnVideoSizeChangedListener(this.mSizeChangedListener);
            this.mMediaPlayer.setOnCompletionListener(this.mCompletionListener);
            this.mMediaPlayer.setOnErrorListener(this.mErrorListener);
            this.mMediaPlayer.setOnInfoListener(this.mInfoListener);
            this.mMediaPlayer.setOnBufferingUpdateListener(this.mBufferingUpdateListener);
            this.mMediaPlayer.setOnSeekCompleteListener(this.mSeekCompleteListener);
            this.mMediaPlayer.setOnTimedTextListener(this.mOnTimedTextListener);
            this.mMediaPlayer.setOnReceivedRtcpSrDataListener(this.mReceivedRtcpSrDataListener);
            this.mMediaPlayer.setOnTookPictureListener(this.mTookPictureListener);
            this.mMediaPlayer.setOnRecordVideoListener(this.mRecordVideoListener);
            this.mMediaPlayer.setOnInsertVideoListener(this.mInsertVideoListener);
            this.mMediaPlayer.setOnReceivedFrameListener(this.mReceivedFrameListener);
            this.mMediaPlayer.setOnReceivedOriginalDataListener(this.mReceivedOriginalDataListener);
            this.mMediaPlayer.setOnDeviceConnectedListener(this.mDeviceConnectedListener);
            this.mCurrentBufferPercentage = 0;
            this.mUri.getScheme();
            this.mMediaPlayer.setDataSource(this.mAppContext, this.mUri, this.mHeaders);
            bindSurfaceHolder(this.mMediaPlayer, this.mSurfaceHolder);
            this.mMediaPlayer.setAudioStreamType(3);
            this.mMediaPlayer.setScreenOnWhilePlaying(true);
            this.mPrepareStartTime = System.currentTimeMillis();
            this.mMediaPlayer.prepareAsync();
            InfoHudViewHolder infoHudViewHolder = this.mHudViewHolder;
            if (infoHudViewHolder != null) {
                infoHudViewHolder.setMediaPlayer(this.mMediaPlayer);
            }
            this.mCurrentState = 1;
            attachMediaController();
        } catch (IOException e2) {
            Log.w(this.TAG, "Unable to open content: " + this.mUri, e2);
            this.mCurrentState = -1;
            this.mTargetState = -1;
            this.mErrorListener.onError(this.mMediaPlayer, 1, 0);
        } catch (IllegalArgumentException e3) {
            Log.w(this.TAG, "Unable to open content: " + this.mUri, e3);
            this.mCurrentState = -1;
            this.mTargetState = -1;
            this.mErrorListener.onError(this.mMediaPlayer, 1, 0);
        }
    }

    public void setMediaController(IMediaController iMediaController) {
        IMediaController iMediaController2 = this.mMediaController;
        if (iMediaController2 != null) {
            iMediaController2.hide();
        }
        this.mMediaController = iMediaController;
        attachMediaController();
    }

    private void attachMediaController() {
        IMediaController iMediaController;
        if (this.mMediaPlayer == null || (iMediaController = this.mMediaController) == null) {
            return;
        }
        iMediaController.setMediaPlayer(this);
        this.mMediaController.setAnchorView(getParent() instanceof View ? (View) getParent() : this);
        this.mMediaController.setEnabled(isInPlaybackState());
    }

    public void setOnPreparedListener(IVideoView.OnPreparedListener onPreparedListener) {
        this.mOnPreparedListener = onPreparedListener;
    }

    public void setOnCompletionListener(IVideoView.OnCompletionListener onCompletionListener) {
        this.mOnCompletionListener = onCompletionListener;
    }

    public void setOnErrorListener(IVideoView.OnErrorListener onErrorListener) {
        this.mOnErrorListener = onErrorListener;
    }

    public void setOnInfoListener(IVideoView.OnInfoListener onInfoListener) {
        this.mOnInfoListener = onInfoListener;
    }

    public void setOnReceivedRtcpSrDataListener(IVideoView.OnReceivedRtcpSrDataListener onReceivedRtcpSrDataListener) {
        this.mOnReceivedRtcpSrDataListener = onReceivedRtcpSrDataListener;
    }

    public void setOnReceivedDataListener(IVideoView.OnReceivedDataListener onReceivedDataListener) {
        this.mOnReceivedDataListener = onReceivedDataListener;
    }

    public void setOnTookPictureListener(IVideoView.OnTookPictureListener onTookPictureListener) {
        this.mOnTookPictureListener = onTookPictureListener;
    }

    public void setOnRecordVideoListener(IVideoView.OnRecordVideoListener onRecordVideoListener) {
        this.mOnRecordVideoListener = onRecordVideoListener;
    }

    public void setOnInsertVideoListener(IVideoView.OnInsertVideoListener onInsertVideoListener) {
        this.mOnInsertVideoListener = onInsertVideoListener;
    }

    public void setOnReceivedFrameListener(IVideoView.OnReceivedFrameListener onReceivedFrameListener) {
        this.mOnReceivedFrameListener = onReceivedFrameListener;
    }

    public void setOnReceivedOriginalDataListener(IVideoView.OnReceivedOriginalDataListener onReceivedOriginalDataListener) {
        this.mOnReceivedOriginalDataListener = onReceivedOriginalDataListener;
    }

    public void setOnDeviceConnectedListener(IVideoView.OnDeviceConnectedListener onDeviceConnectedListener) {
        this.mOnDeviceConnectedListener = onDeviceConnectedListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindSurfaceHolder(IMediaPlayer iMediaPlayer, IRenderView.ISurfaceHolder iSurfaceHolder) {
        if (iMediaPlayer == null) {
            return;
        }
        if (iSurfaceHolder == null) {
            iMediaPlayer.setDisplay(null);
        } else {
            iSurfaceHolder.bindToMediaPlayer(iMediaPlayer);
        }
    }

    public void releaseWithoutStop() {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer != null) {
            iMediaPlayer.setDisplay(null);
        }
    }

    public void release(boolean z) {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer != null) {
            iMediaPlayer.reset();
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
            this.mCurrentState = 0;
            if (z) {
                this.mTargetState = 0;
            }
            ((AudioManager) this.mAppContext.getSystemService("audio")).abandonAudioFocus(null);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isInPlaybackState() || this.mMediaController == null) {
            return false;
        }
        toggleMediaControlsVisiblity();
        return false;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!isInPlaybackState() || this.mMediaController == null) {
            return false;
        }
        toggleMediaControlsVisiblity();
        return false;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        boolean z = (i2 == 4 || i2 == 24 || i2 == 25 || i2 == 164 || i2 == 82 || i2 == 5 || i2 == 6) ? false : true;
        if (isInPlaybackState() && z && this.mMediaController != null) {
            if (i2 == 79 || i2 == 85) {
                if (this.mMediaPlayer.isPlaying()) {
                    pause();
                    this.mMediaController.show();
                } else {
                    start();
                    this.mMediaController.hide();
                }
                return true;
            }
            if (i2 == 126) {
                if (!this.mMediaPlayer.isPlaying()) {
                    start();
                    this.mMediaController.hide();
                }
                return true;
            }
            if (i2 == 86 || i2 == 127) {
                if (this.mMediaPlayer.isPlaying()) {
                    pause();
                    this.mMediaController.show();
                }
                return true;
            }
            toggleMediaControlsVisiblity();
        }
        return super.onKeyDown(i2, keyEvent);
    }

    private void toggleMediaControlsVisiblity() {
        if (this.mMediaController.isShowing()) {
            this.mMediaController.hide();
        } else {
            this.mMediaController.show();
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void start() {
        if (isInPlaybackState()) {
            this.mMediaPlayer.start();
            this.mCurrentState = 3;
        }
        this.mTargetState = 3;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        if (isInPlaybackState() && this.mMediaPlayer.isPlaying()) {
            this.mMediaPlayer.pause();
            this.mCurrentState = 4;
        }
        this.mTargetState = 4;
    }

    public void suspend() {
        release(false);
    }

    public void resume() {
        openVideo();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        if (isInPlaybackState()) {
            return (int) this.mMediaPlayer.getDuration();
        }
        return -1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        if (isInPlaybackState()) {
            return (int) this.mMediaPlayer.getCurrentPosition();
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int i2) {
        if (isInPlaybackState()) {
            this.mSeekStartTime = System.currentTimeMillis();
            this.mMediaPlayer.seekTo(i2);
            this.mSeekWhenPrepared = 0;
            return;
        }
        this.mSeekWhenPrepared = i2;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return isInPlaybackState() && this.mMediaPlayer.isPlaying();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        if (this.mMediaPlayer != null) {
            return this.mCurrentBufferPercentage;
        }
        return 0;
    }

    private boolean isInPlaybackState() {
        int i2;
        return (this.mMediaPlayer == null || (i2 = this.mCurrentState) == -1 || i2 == 0 || i2 == 1) ? false : true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return this.mCanPause;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return this.mCanSeekBack;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return this.mCanSeekForward;
    }

    IjkMediaPlayer ijkplayerInstance(IMediaPlayer iMediaPlayer) {
        if (iMediaPlayer instanceof IjkMediaPlayer) {
            return (IjkMediaPlayer) iMediaPlayer;
        }
        return null;
    }

    private void doBackgroundTask(String str, Runnable runnable) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        new Handler(handlerThread.getLooper()).post(runnable);
    }

    public void sendRtcpRrData(byte[] bArr) throws IllegalStateException {
        if (this.mMediaPlayer == null || !isPlaying()) {
            return;
        }
        this.mMediaPlayer.sendRtcpRrData(bArr);
    }

    public void sendData(byte[] bArr) throws IllegalStateException {
        if (this.mMediaPlayer == null || !isPlaying()) {
            return;
        }
        byte[] bArr2 = this._data;
        if (bArr2 == null || bArr2.length != bArr.length + 3) {
            this._data = new byte[bArr.length + 3];
        }
        byte b2 = 0;
        for (byte b3 : bArr) {
            b2 = (byte) (b2 ^ b3);
        }
        byte b4 = (byte) (~b2);
        byte[] bArr3 = this._data;
        bArr3[0] = 102;
        System.arraycopy(bArr, 0, bArr3, 1, bArr.length);
        byte[] bArr4 = this._data;
        bArr4[bArr.length + 1] = b4;
        bArr4[bArr.length + 2] = -103;
        this.mMediaPlayer.sendRtcpRrData(bArr4);
    }

    public void takePicture(final String str, final String str2, final int i2, final int i3, final int i4) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        if (this.mMediaPlayer == null || !isPlaying()) {
            return;
        }
        doBackgroundTask("takePicture", new Runnable() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.17
            @Override // java.lang.Runnable
            public void run() {
                try {
                    IjkVideoView.this.mMediaPlayer.takePicture(str, str2, i2, i3, i4);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });
    }

    public void startRecordVideo(final String str, final String str2, final int i2, final int i3) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        if (this.mMediaPlayer == null || !isPlaying()) {
            return;
        }
        doBackgroundTask("startRecordVideo", new Runnable() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.18
            @Override // java.lang.Runnable
            public void run() {
                try {
                    IjkVideoView.this.mMediaPlayer.startRecordVideo(str, str2, i2, i3);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });
    }

    public void stopRecordVideo() throws IllegalStateException {
        if (this.mMediaPlayer != null) {
            doBackgroundTask("startRecordVideo", new Runnable() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.19
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        IjkVideoView.this.mMediaPlayer.stopRecordVideo();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            });
        }
    }

    public void prestartInsertVideo(String str, String str2, int i2, int i3) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        IjkMediaPlayer ijkplayerInstance = ijkplayerInstance(this.mMediaPlayer);
        if (ijkplayerInstance != null) {
            ijkplayerInstance.prestartInsertVideo(str, str2, i2, i3);
        }
    }

    public void startInsertVideo(final int i2, final int i3, final int i4) throws IllegalStateException {
        if (this.mMediaPlayer == null || !isPlaying()) {
            return;
        }
        doBackgroundTask("startInsertVideo", new Runnable() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.20
            @Override // java.lang.Runnable
            public void run() {
                try {
                    IjkVideoView.this.mMediaPlayer.startInsertVideo(i2, i3, i4);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });
    }

    public void insertVideoData(final byte[] bArr, final int i2, final boolean z) throws IllegalStateException {
        if (this.mMediaPlayer == null || !isPlaying()) {
            return;
        }
        doBackgroundTask("insertVideoData", new Runnable() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.21
            @Override // java.lang.Runnable
            public void run() {
                try {
                    IjkVideoView.this.mMediaPlayer.insertVideoData(bArr, i2, z);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });
    }

    public void stopInsertVideo() throws IllegalStateException {
        if (this.mMediaPlayer == null || !isPlaying()) {
            return;
        }
        doBackgroundTask("stopInsertVideo", new Runnable() { // from class: tv.danmaku.ijk.media.widget.IjkVideoView.22
            @Override // java.lang.Runnable
            public void run() {
                try {
                    IjkVideoView.this.mMediaPlayer.stopInsertVideo();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });
    }

    public void setOutputVideo(boolean z) throws IllegalStateException {
        if (ijkplayerInstance(this.mMediaPlayer) != null) {
            this.mMediaPlayer.setOutputVideo(z);
        }
    }

    public void setOutputOriginalVideo(boolean z) throws IllegalStateException {
        IjkMediaPlayer ijkplayerInstance = ijkplayerInstance(this.mMediaPlayer);
        if (ijkplayerInstance != null) {
            ijkplayerInstance.setOutputOriginalVideo(z);
        }
    }

    public boolean isVrMode() {
        return this.vrMode;
    }

    public void setVrMode(boolean z) throws IllegalStateException {
        if (this.mMediaPlayer != null && isPlaying() && this.mMediaPlayer.setVrMode(z)) {
            this.vrMode = z;
            this.vrStretched = false;
        }
    }

    public void setStretchVrMode(boolean z, boolean z2) throws IllegalStateException {
        IjkMediaPlayer ijkplayerInstance = ijkplayerInstance(this.mMediaPlayer);
        if (ijkplayerInstance != null && isPlaying() && ijkplayerInstance.setStretchedVrMode(z, z2)) {
            this.vrMode = z;
            this.vrStretched = z2;
        }
    }

    public void setVideoRotation(int i2) {
        IRenderView iRenderView = this.mRenderView;
        if (iRenderView != null) {
            iRenderView.setVideoRotation(i2);
        }
    }

    public boolean isRotation180() {
        return this.rotation180;
    }

    public void setRotation180(boolean z) {
        IjkMediaPlayer ijkplayerInstance = ijkplayerInstance(this.mMediaPlayer);
        if (ijkplayerInstance != null) {
            ijkplayerInstance.setRotation180(z);
            this.rotation180 = z;
        }
    }

    public void setScreenCoordRect(float f2, float f3, float f4, float f5) throws IllegalStateException {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer != null) {
            iMediaPlayer.setTexcoordRect(f2, f5, f4, f3);
        }
    }

    public void resetScreenCoordRect() {
        setScreenCoordRect(0.0f, 0.0f, 1.0f, 1.0f);
    }

    public void setVideoFilter(String str, String str2, String str3, boolean z) {
        IjkMediaPlayer ijkplayerInstance = ijkplayerInstance(this.mMediaPlayer);
        if (ijkplayerInstance != null) {
            ijkplayerInstance.setVideoFilter(str, str2, str3, z);
        }
    }

    public void setScale(float f2) {
        IjkMediaPlayer ijkplayerInstance = ijkplayerInstance(this.mMediaPlayer);
        if (ijkplayerInstance != null) {
            ijkplayerInstance.setScale(f2);
        }
    }

    public float getScale() {
        IjkMediaPlayer ijkplayerInstance = ijkplayerInstance(this.mMediaPlayer);
        if (ijkplayerInstance != null) {
            return ijkplayerInstance.getScale();
        }
        return 1.0f;
    }

    public void skipFrame(int i2) {
        IjkMediaPlayer ijkplayerInstance = ijkplayerInstance(this.mMediaPlayer);
        if (ijkplayerInstance != null) {
            ijkplayerInstance.skipFrame(i2);
        }
    }

    public void skipFrameInMS(long j2) {
        IjkMediaPlayer ijkplayerInstance = ijkplayerInstance(this.mMediaPlayer);
        if (ijkplayerInstance != null) {
            ijkplayerInstance.skipFrameInMS(j2);
        }
    }

    public void stopSkipFrame() {
        IjkMediaPlayer ijkplayerInstance = ijkplayerInstance(this.mMediaPlayer);
        if (ijkplayerInstance != null) {
            ijkplayerInstance.stopSkipFrame();
        }
    }

    public void dropRecordFrame(int i2) {
        IjkMediaPlayer ijkplayerInstance = ijkplayerInstance(this.mMediaPlayer);
        if (ijkplayerInstance != null) {
            ijkplayerInstance.dropRecordFrame(i2);
        }
    }

    public float getDefineFramerate() {
        IjkMediaPlayer ijkplayerInstance = ijkplayerInstance(this.mMediaPlayer);
        if (ijkplayerInstance != null) {
            return ijkplayerInstance.getVideoDefineFramesPerSecond();
        }
        return 0.0f;
    }

    public float getOutputFramerate() {
        IjkMediaPlayer ijkplayerInstance = ijkplayerInstance(this.mMediaPlayer);
        if (ijkplayerInstance != null) {
            return ijkplayerInstance.getVideoOutputFramesPerSecond();
        }
        return 0.0f;
    }

    public float getDecodeFramerate() {
        IjkMediaPlayer ijkplayerInstance = ijkplayerInstance(this.mMediaPlayer);
        if (ijkplayerInstance != null) {
            return ijkplayerInstance.getVideoDecodeFramesPerSecond();
        }
        return 0.0f;
    }

    public void setVideoForceFramerate(float f2) {
        IjkMediaPlayer ijkplayerInstance = ijkplayerInstance(this.mMediaPlayer);
        if (ijkplayerInstance != null) {
            ijkplayerInstance.setVideoForceFramerate(f2);
        }
    }

    public int toggleAspectRatio() {
        int i2 = this.mCurrentAspectRatioIndex + 1;
        this.mCurrentAspectRatioIndex = i2;
        int[] iArr = s_allAspectRatio;
        int length = i2 % iArr.length;
        this.mCurrentAspectRatioIndex = length;
        int i3 = iArr[length];
        this.mCurrentAspectRatio = i3;
        IRenderView iRenderView = this.mRenderView;
        if (iRenderView != null) {
            iRenderView.setAspectRatio(i3);
        }
        return this.mCurrentAspectRatio;
    }

    public void setAspectRatio(int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = s_allAspectRatio;
            if (i3 >= iArr.length) {
                break;
            }
            if (i2 == iArr[i3]) {
                this.mCurrentAspectRatioIndex = i3;
                break;
            }
            i3++;
        }
        this.mCurrentAspectRatio = i2;
        IRenderView iRenderView = this.mRenderView;
        if (iRenderView != null) {
            iRenderView.setAspectRatio(i2);
        }
    }

    private void initRenders() {
        this.mCurrentRender = 1;
        setRender(1);
    }

    public IMediaPlayer createPlayer() {
        if (this.mUri == null) {
            return null;
        }
        IjkMediaPlayer ijkMediaPlayer = new IjkMediaPlayer();
        IjkMediaPlayer.native_setLogLevel(4);
        IjkMpOptions ijkMpOptions = this.mOptions;
        if (ijkMpOptions == null) {
            return ijkMediaPlayer;
        }
        ijkMpOptions.applyToMediaPlayer(ijkMediaPlayer);
        return ijkMediaPlayer;
    }

    private void initBackground() {
        this.mEnableBackgroundPlay = false;
    }

    public boolean isBackgroundPlayEnabled() {
        return this.mEnableBackgroundPlay;
    }

    public void enterBackground() {
        MediaPlayerService.setMediaPlayer(this.mMediaPlayer);
    }

    public void stopBackgroundPlay() {
        MediaPlayerService.setMediaPlayer(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void showMediaInfo() {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tv.danmaku.ijk.media.widget.IjkVideoView.showMediaInfo():void");
    }

    private String buildResolution(int i2, int i3, int i4, int i5) {
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append(" x ");
        sb.append(i3);
        if (i4 > 1 || i5 > 1) {
            sb.append(C7198a.i.f17667d);
            sb.append(i4);
            sb.append(":");
            sb.append(i5);
            sb.append(C7198a.i.f17669e);
        }
        return sb.toString();
    }

    private String buildTimeMilli(long j2) {
        long j3 = j2 / 1000;
        long j4 = j3 / 3600;
        long j5 = (j3 % 3600) / 60;
        long j6 = j3 % 60;
        return j2 <= 0 ? "--:--" : j4 >= 100 ? String.format(Locale.US, "%d:%02d:%02d", Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6)) : j4 > 0 ? String.format(Locale.US, "%02d:%02d:%02d", Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6)) : String.format(Locale.US, "%02d:%02d", Long.valueOf(j5), Long.valueOf(j6));
    }

    private String buildTrackType(int i2) {
        Context context = getContext();
        if (i2 == 1) {
            return context.getString(C9349R.string.TrackType_video);
        }
        if (i2 == 2) {
            return context.getString(C9349R.string.TrackType_audio);
        }
        if (i2 == 3) {
            return context.getString(C9349R.string.TrackType_timedtext);
        }
        if (i2 == 4) {
            return context.getString(C9349R.string.TrackType_subtitle);
        }
        if (i2 == 5) {
            return context.getString(C9349R.string.TrackType_metadata);
        }
        return context.getString(C9349R.string.TrackType_unknown);
    }

    private String buildLanguage(String str) {
        return TextUtils.isEmpty(str) ? C7963C.LANGUAGE_UNDETERMINED : str;
    }

    public ITrackInfo[] getTrackInfo() {
        IMediaPlayer iMediaPlayer = this.mMediaPlayer;
        if (iMediaPlayer == null) {
            return null;
        }
        return iMediaPlayer.getTrackInfo();
    }

    public void selectTrack(int i2) {
        MediaPlayerCompat.selectTrack(this.mMediaPlayer, i2);
    }

    public void deselectTrack(int i2) {
        MediaPlayerCompat.deselectTrack(this.mMediaPlayer, i2);
    }

    public int getSelectedTrack(int i2) {
        return MediaPlayerCompat.getSelectedTrack(this.mMediaPlayer, i2);
    }

    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    public int getVideoHeight() {
        return this.mVideoHeight;
    }
}
