package com.cooingdv.rcufo.fragment;

import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.amazon.device.ads.DtbConstants;
import com.cooingdv.rcufo.C3197R;
import com.cooingdv.rcufo.activity.BrowseFileActivity;
import com.cooingdv.rcufo.adapter.TopListViewAdapter;
import com.cooingdv.rcufo.base.BaseFragment;
import com.cooingdv.rcufo.base.MainApplication;
import com.cooingdv.rcufo.fragment.DeviceBLFragment;
import com.cooingdv.rcufo.interfaces.OnMjpegListener;
import com.cooingdv.rcufo.interfaces.OnMusicComposeListener;
import com.cooingdv.rcufo.interfaces.OnSocketListener;
import com.cooingdv.rcufo.libs.HorizontalListView;
import com.cooingdv.rcufo.libs.MyScaleView;
import com.cooingdv.rcufo.libs.RockerView;
import com.cooingdv.rcufo.libs.TrackView;
import com.cooingdv.rcufo.libs.verticalseekbar.VerticalSeekBar;
import com.cooingdv.rcufo.models.GravityModel;
import com.cooingdv.rcufo.models.VideoModel;
import com.cooingdv.rcufo.socket.SocketClient;
import com.cooingdv.rcufo.thread.MjpegThread;
import com.cooingdv.rcufo.thread.MyTimer;
import com.cooingdv.rcufo.tools.BufChangeHex;
import com.cooingdv.rcufo.tools.FlyController;
import com.cooingdv.rcufo.tools.IConstants;
import com.cooingdv.rcufo.tools.PreferencesHelper;
import com.cooingdv.rcufo.tools.ScanFilesHelper;
import com.cooingdv.rcufo.tools.ScreenSensorHelper;
import com.cooingdv.rcufo.tools.TimeFormater;
import com.cooingdv.rcufo.tools.TrackAnimationListener;
import com.cooingdv.rcufo.utils.AppUtils;
import com.cooingdv.rcufo.utils.BitmapUtil;
import com.cooingdv.rcufo.utils.Dbug;
import com.cooingdv.rcufo.utils.MusicUtils;
import com.cooingdv.rcufo.utils.RecognitionUtils;
import com.cooingdv.rcufo.utils.SoundUtils;
import com.cooingdv.rcufo.utils.StorageUtil;
import com.cooingdv.rcufo.utils.WifiIdUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes2.dex */
public class DeviceBLFragment extends BaseFragment implements View.OnClickListener, AdapterView.OnItemClickListener, RockerView.OnShakeListener, GravityModel.OnOperationListener, TrackView.OnTrackListener, TrackAnimationListener.AnimatorTrackListener, OnMusicComposeListener, SeekBar.OnSeekBarChangeListener, View.OnTouchListener, OnMjpegListener, RockerView.OnAngleChangeListener {
    private static final long DEFAULT_VIDEO_SIZE = 31457280;
    private static final int MSG_GESTURE_TOAST = 43972;
    private static final int MSG_UPDATE_RECORDING_UI = 43971;
    private static final int OPERATION_ADD = 1;
    private static final int OPERATION_DEL = 0;
    private RelativeLayout LayoutControlMode;
    private TopListViewAdapter adapter;
    private ImageView air;
    private int airHeight;
    private int airWidth;
    private ViewPropertyAnimator animator;
    private AssetManager assetManager;
    private ImageView btnEmergencyStop;
    private ImageView btnGesture;
    private ImageView btnGravitySensor;
    private ImageView btnGyro;
    private ImageView btnLand;
    private ImageView btnMusic;
    private ImageView btnOrientation;
    private ImageView btnPortraitBack;
    private ImageView btnPortraitGesture;
    private ImageView btnPortraitMedia;
    private ImageView btnPortraitMenu;
    private ImageView btnPortraitPhoto;
    private ImageView btnPortraitRotate;
    private ImageView btnPortraitScreen;
    private ImageView btnPortraitSwitch;
    private ImageView btnPortraitVideo;
    private ImageView btnScale;
    private ImageView btnTakeoff;
    private ImageView btnTurn360;
    private ImageView btnVRMode;
    private Timer frameTimer;
    private Timer gestureTimer;
    private MyScaleView horizontalBar;
    private MyScaleView horizontalCenterBar;
    private boolean isLeftLimit;
    private boolean isMusicComposing;
    private boolean isRightLimit;
    private boolean isTakingControl;
    private ImageView ivBg;
    private ImageView ivBg2;
    private ImageView ivGestureType;
    private ImageView ivLeftBgRocker;
    private ImageView ivMVMode;
    private ImageView ivRecordNumber;
    private ImageView ivRightBgRocker;
    private LinearLayout layoutBtnPortrait;
    private RelativeLayout layoutControlRightDraw;
    private RelativeLayout layoutControlRightRocker;
    private LinearLayout layoutDownMenu;
    private LinearLayout layoutPortrait;
    private LinearLayout layoutScaleSeek;
    private RelativeLayout layoutVideoView;
    private LinearLayout layoutViewMode;
    private FlyController mFlyController;
    private ScreenSensorHelper mSensorHelper;
    private VerticalSeekBar mVerticalSeekBar;
    private byte[] mVideoData;
    private MjpegThread mjpegThread;
    private ImageView mjpegView;
    private ImageView mjpegView2;
    private GravityModel model;
    private String musicName;
    private String musicPath;
    private MusicUtils musicUtils;
    private MyTimer myTimer;
    private ProgressBar progressBarMusic;
    private RockerView rvHorizontal;
    private RockerView rvVertical;
    private String savePhotoName;
    private String savePhotoPath;
    private RelativeLayout scaleViewLayout1;
    private RelativeLayout scaleViewLayout2;
    private RelativeLayout scaleViewLayout3;
    private ScanFilesHelper scanFilesHelper;
    private float startX;
    private float startY;
    private HorizontalListView topListView;
    private TrackView trackView;
    private TextView tvPortraitTime;
    private TextView tvScale;
    private MyScaleView verticalBar;
    private VideoModel videoModel;
    private int noCardRecordMax = 30;
    private int deviceVideoTime = 0;
    private boolean noCardRecording = false;
    private boolean noCardTaking = false;
    private boolean isVarMode = false;
    private boolean isSupport = false;
    private int horizontalCurrentValue = 0;
    private int horizontalCenterCurrentValue = 0;
    private int verticalCurrentValue = 0;
    private int fakeResolutionType = 0;
    private int numPhoto = 0;
    private int numVideo = 0;
    private int palmCount = 0;
    private boolean isRecognition = false;
    private int[] recordNumber = {C3197R.mipmap.gesture_countdown_3, C3197R.mipmap.gesture_countdown_2, C3197R.mipmap.gesture_countdown_1};
    private int recordNumberIndex = 0;
    private float lastScaleX = 0.0f;
    private float lastScaleY = 0.0f;
    private int musicType = 0;
    private Handler mHandler = new Handler(new C32261());
    private int currPower = 4;
    ArrayList<String> topList = new ArrayList<>();
    ArrayList<String> topList2 = new ArrayList<>();
    private OnSocketListener mOnSocketListener = new C32283();

    @Override // com.cooingdv.rcufo.libs.RockerView.OnShakeListener
    public void direction(RockerView rockerView, RockerView.Direction direction, double d2, int i2, int i3) {
    }

    @Override // com.cooingdv.rcufo.libs.RockerView.OnAngleChangeListener
    public void onFinish() {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    static /* synthetic */ int access$1308(DeviceBLFragment deviceBLFragment) {
        int i2 = deviceBLFragment.recordNumberIndex;
        deviceBLFragment.recordNumberIndex = i2 + 1;
        return i2;
    }

    static /* synthetic */ int access$3708(DeviceBLFragment deviceBLFragment) {
        int i2 = deviceBLFragment.palmCount;
        deviceBLFragment.palmCount = i2 + 1;
        return i2;
    }

    /* renamed from: com.cooingdv.rcufo.fragment.DeviceBLFragment$1 */
    class C32261 implements Handler.Callback {
        C32261() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (DeviceBLFragment.this.getActivity() != null && DeviceBLFragment.this.isAdded() && message != null) {
                switch (message.what) {
                    case DeviceBLFragment.MSG_UPDATE_RECORDING_UI /* 43971 */:
                        if (DeviceBLFragment.this.myTimer != null && DeviceBLFragment.this.myTimer.isTimerRunning()) {
                            int intValue = ((Integer) message.obj).intValue();
                            String showRecordingTimeFormat = TimeFormater.showRecordingTimeFormat(intValue);
                            if (!TextUtils.isEmpty(showRecordingTimeFormat)) {
                                DeviceBLFragment.this.adapter.setTimer(showRecordingTimeFormat);
                                DeviceBLFragment.this.adapter.notifyDataSetChanged();
                            }
                            if (DeviceBLFragment.this.tvPortraitTime.getVisibility() == 0) {
                                DeviceBLFragment.this.tvPortraitTime.setText(showRecordingTimeFormat);
                            }
                            if (DeviceBLFragment.this.mFlyController.isMusicMode() && (intValue * 1000) + 2000 > DeviceBLFragment.this.musicUtils.getDuration()) {
                                DeviceBLFragment.this.stopNoCardRecording();
                                break;
                            }
                        }
                        break;
                    case DeviceBLFragment.MSG_GESTURE_TOAST /* 43972 */:
                        if (!DeviceBLFragment.this.isRecognition) {
                            int[] iArr = (int[]) message.obj;
                            int i2 = iArr[0];
                            DeviceBLFragment.this.isRecognition = true;
                            if (i2 != 2) {
                                if (i2 == 1) {
                                    if (DeviceBLFragment.this.noCardRecording) {
                                        DeviceBLFragment.this.gestureRecogFrame(iArr);
                                        DeviceBLFragment.this.topListView.performItemClick(DeviceBLFragment.this.topListView.getChildAt(2), 2, DeviceBLFragment.this.topListView.getItemIdAtPosition(2));
                                        DeviceBLFragment.this.mHandler.postDelayed(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                DeviceBLFragment.this.isRecognition = false;
                                                DeviceBLFragment.this.layoutVideoView.removeAllViews();
                                            }
                                        }, 2000L);
                                        break;
                                    } else {
                                        DeviceBLFragment.this.gestureRecogFrame(iArr);
                                        DeviceBLFragment.this.ivGestureType.setVisibility(0);
                                        DeviceBLFragment.this.ivGestureType.setImageResource(C3197R.mipmap.gesture_fist_red);
                                        DeviceBLFragment.this.ivRecordNumber.setVisibility(0);
                                        DeviceBLFragment.this.ivRecordNumber.setImageResource(DeviceBLFragment.this.recordNumber[DeviceBLFragment.this.recordNumberIndex]);
                                        DeviceBLFragment.access$1308(DeviceBLFragment.this);
                                        DeviceBLFragment.this.mHandler.postDelayed(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment.1.3
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                if (DeviceBLFragment.this.recordNumberIndex == 3) {
                                                    DeviceBLFragment.this.ivGestureType.setVisibility(8);
                                                    DeviceBLFragment.this.ivRecordNumber.setVisibility(8);
                                                    DeviceBLFragment.this.layoutVideoView.removeAllViews();
                                                    DeviceBLFragment.this.topListView.performItemClick(DeviceBLFragment.this.topListView.getChildAt(2), 2, DeviceBLFragment.this.topListView.getItemIdAtPosition(2));
                                                } else {
                                                    DeviceBLFragment.this.ivRecordNumber.setImageResource(DeviceBLFragment.this.recordNumber[DeviceBLFragment.this.recordNumberIndex]);
                                                }
                                                DeviceBLFragment.access$1308(DeviceBLFragment.this);
                                                if (DeviceBLFragment.this.recordNumberIndex > 3) {
                                                    DeviceBLFragment.this.mHandler.postDelayed(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment.1.3.1
                                                        @Override // java.lang.Runnable
                                                        public void run() {
                                                            DeviceBLFragment.this.isRecognition = false;
                                                            DeviceBLFragment.this.recordNumberIndex = 0;
                                                        }
                                                    }, 2000L);
                                                } else {
                                                    DeviceBLFragment.this.mHandler.postDelayed(this, 1000L);
                                                }
                                            }
                                        }, 1000L);
                                        break;
                                    }
                                }
                            } else if (DeviceBLFragment.this.noCardTaking || DeviceBLFragment.this.noCardRecording) {
                                DeviceBLFragment.this.isRecognition = false;
                                break;
                            } else {
                                DeviceBLFragment.this.gestureRecogFrame(iArr);
                                DeviceBLFragment.this.ivGestureType.setVisibility(0);
                                DeviceBLFragment.this.ivGestureType.setImageResource(C3197R.mipmap.gesture_rpalm_red);
                                DeviceBLFragment.this.ivRecordNumber.setVisibility(0);
                                DeviceBLFragment.this.ivRecordNumber.setImageResource(DeviceBLFragment.this.recordNumber[DeviceBLFragment.this.recordNumberIndex]);
                                DeviceBLFragment.access$1308(DeviceBLFragment.this);
                                DeviceBLFragment.this.mHandler.postDelayed(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (DeviceBLFragment.this.recordNumberIndex == 3) {
                                            DeviceBLFragment.this.ivGestureType.setVisibility(8);
                                            DeviceBLFragment.this.ivRecordNumber.setVisibility(8);
                                            DeviceBLFragment.this.layoutVideoView.removeAllViews();
                                            DeviceBLFragment.this.topListView.performItemClick(DeviceBLFragment.this.topListView.getChildAt(1), 1, DeviceBLFragment.this.topListView.getItemIdAtPosition(1));
                                        } else {
                                            DeviceBLFragment.this.ivRecordNumber.setImageResource(DeviceBLFragment.this.recordNumber[DeviceBLFragment.this.recordNumberIndex]);
                                        }
                                        DeviceBLFragment.access$1308(DeviceBLFragment.this);
                                        if (DeviceBLFragment.this.recordNumberIndex > 3) {
                                            DeviceBLFragment.this.mHandler.postDelayed(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment.1.1.1
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    DeviceBLFragment.this.isRecognition = false;
                                                    DeviceBLFragment.this.recordNumberIndex = 0;
                                                }
                                            }, 2000L);
                                        } else {
                                            DeviceBLFragment.this.mHandler.postDelayed(this, 1000L);
                                        }
                                    }
                                }, 1000L);
                                break;
                            }
                        } else {
                            return false;
                        }
                        break;
                }
            }
            return false;
        }
    }

    @Override // com.cooingdv.rcufo.interfaces.OnMjpegListener
    public void onFrame(final Bitmap bitmap) {
        this.mHandler.post(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment.2
            @Override // java.lang.Runnable
            public void run() {
                DeviceBLFragment.this.mjpegView.setImageBitmap(bitmap);
                if (DeviceBLFragment.this.isVarMode) {
                    DeviceBLFragment.this.mjpegView2.setImageBitmap(bitmap);
                }
            }
        });
    }

    @Override // com.cooingdv.rcufo.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate;
        if (PreferencesHelper.getSharedPreferences(getContext()).getBoolean(IConstants.RIGHT_HAND_MODE, false)) {
            inflate = layoutInflater.inflate(C3197R.layout.fragment_device_right_hand, viewGroup, false);
        } else {
            inflate = layoutInflater.inflate(C3197R.layout.fragment_device, viewGroup, false);
        }
        this.LayoutControlMode = (RelativeLayout) inflate.findViewById(C3197R.id.device_control_mode);
        this.layoutControlRightRocker = (RelativeLayout) inflate.findViewById(C3197R.id.view_control_right_rocker);
        this.layoutControlRightDraw = (RelativeLayout) inflate.findViewById(C3197R.id.view_control_right_draw);
        this.scaleViewLayout1 = (RelativeLayout) inflate.findViewById(C3197R.id.view_control_layout1);
        this.scaleViewLayout2 = (RelativeLayout) inflate.findViewById(C3197R.id.view_control_layout2);
        this.scaleViewLayout3 = (RelativeLayout) inflate.findViewById(C3197R.id.view_control_layout3);
        this.layoutViewMode = (LinearLayout) inflate.findViewById(C3197R.id.device_view_mode);
        this.layoutDownMenu = (LinearLayout) inflate.findViewById(C3197R.id.device_view_down_menu);
        this.topListView = (HorizontalListView) inflate.findViewById(C3197R.id.bar_device_top_list_view);
        this.layoutVideoView = (RelativeLayout) inflate.findViewById(C3197R.id.device_video_view_layout);
        this.ivBg = (ImageView) inflate.findViewById(C3197R.id.iv_bg);
        this.ivBg2 = (ImageView) inflate.findViewById(C3197R.id.iv_bg2);
        ImageView imageView = (ImageView) inflate.findViewById(C3197R.id.device_video_view);
        this.mjpegView = imageView;
        imageView.setOnTouchListener(this);
        this.mjpegView2 = (ImageView) inflate.findViewById(C3197R.id.device_video_view2);
        ImageView imageView2 = (ImageView) inflate.findViewById(C3197R.id.view_control_device_take_off);
        this.btnTakeoff = imageView2;
        imageView2.setOnClickListener(this);
        ImageView imageView3 = (ImageView) inflate.findViewById(C3197R.id.view_control_device_land);
        this.btnLand = imageView3;
        imageView3.setOnClickListener(this);
        ((ImageView) inflate.findViewById(C3197R.id.view_device_mode_headmode)).setOnClickListener(this);
        ImageView imageView4 = (ImageView) inflate.findViewById(C3197R.id.view_device_mode_turn360);
        this.btnTurn360 = imageView4;
        imageView4.setOnClickListener(this);
        ((ImageView) inflate.findViewById(C3197R.id.view_device_mode_track)).setOnClickListener(this);
        ImageView imageView5 = (ImageView) inflate.findViewById(C3197R.id.view_control_device_emergency_stop);
        this.btnEmergencyStop = imageView5;
        imageView5.setOnClickListener(this);
        ImageView imageView6 = (ImageView) inflate.findViewById(C3197R.id.view_device_mode_gravity_sensor);
        this.btnGravitySensor = imageView6;
        imageView6.setOnClickListener(this);
        ImageView imageView7 = (ImageView) inflate.findViewById(C3197R.id.view_device_mode_gyroscope);
        this.btnGyro = imageView7;
        imageView7.setOnClickListener(this);
        ImageView imageView8 = (ImageView) inflate.findViewById(C3197R.id.view_device_mode_gesture);
        this.btnGesture = imageView8;
        imageView8.setOnClickListener(this);
        this.ivRecordNumber = (ImageView) inflate.findViewById(C3197R.id.device_video_gesture_iv);
        this.ivGestureType = (ImageView) inflate.findViewById(C3197R.id.down_menu_im_gesture_type);
        ImageView imageView9 = (ImageView) inflate.findViewById(C3197R.id.view_device_mode_vr);
        this.btnVRMode = imageView9;
        imageView9.setOnClickListener(this);
        ImageView imageView10 = (ImageView) inflate.findViewById(C3197R.id.down_menu_btn_music);
        this.btnMusic = imageView10;
        imageView10.setOnClickListener(this);
        this.ivMVMode = (ImageView) inflate.findViewById(C3197R.id.device_video_mv_mode);
        ImageView imageView11 = (ImageView) inflate.findViewById(C3197R.id.down_menu_btn_scale);
        this.btnScale = imageView11;
        imageView11.setOnClickListener(this);
        ImageView imageView12 = (ImageView) inflate.findViewById(C3197R.id.down_menu_btn_orientation);
        this.btnOrientation = imageView12;
        imageView12.setOnClickListener(this);
        this.progressBarMusic = (ProgressBar) inflate.findViewById(C3197R.id.device_music_compose_pb);
        this.horizontalBar = (MyScaleView) inflate.findViewById(C3197R.id.view_control_device_horizontal_bar);
        View findViewById = inflate.findViewById(C3197R.id.view_control_device_horizontal_del);
        View findViewById2 = inflate.findViewById(C3197R.id.view_control_device_horizontal_add);
        this.horizontalCenterBar = (MyScaleView) inflate.findViewById(C3197R.id.view_control_device_horizontal_center_bar);
        View findViewById3 = inflate.findViewById(C3197R.id.view_control_device_horizontal_left);
        View findViewById4 = inflate.findViewById(C3197R.id.view_control_device_horizontal_right);
        this.verticalBar = (MyScaleView) inflate.findViewById(C3197R.id.view_control_device_vertical_bar);
        View findViewById5 = inflate.findViewById(C3197R.id.view_control_device_vertical_del);
        View findViewById6 = inflate.findViewById(C3197R.id.view_control_device_vertical_add);
        this.rvVertical = (RockerView) inflate.findViewById(C3197R.id.view_control_device_left_rocker);
        this.rvHorizontal = (RockerView) inflate.findViewById(C3197R.id.view_control_device_right_rocker);
        this.trackView = (TrackView) inflate.findViewById(C3197R.id.view_control_device_track_view);
        this.ivLeftBgRocker = (ImageView) inflate.findViewById(C3197R.id.view_control_device_left_iv);
        this.ivRightBgRocker = (ImageView) inflate.findViewById(C3197R.id.view_control_device_right_iv);
        this.layoutScaleSeek = (LinearLayout) inflate.findViewById(C3197R.id.device_scale_seek_layout);
        this.tvScale = (TextView) inflate.findViewById(C3197R.id.device_view_scale_tv);
        VerticalSeekBar verticalSeekBar = (VerticalSeekBar) inflate.findViewById(C3197R.id.device_view_scale_seek_progress);
        this.mVerticalSeekBar = verticalSeekBar;
        verticalSeekBar.setMax(50);
        this.mVerticalSeekBar.setOnSeekBarChangeListener(this);
        findViewById.setOnClickListener(this);
        findViewById2.setOnClickListener(this);
        findViewById3.setOnClickListener(this);
        findViewById4.setOnClickListener(this);
        findViewById5.setOnClickListener(this);
        findViewById6.setOnClickListener(this);
        this.topListView.setOnItemClickListener(this);
        this.rvVertical.setFixHeight(false);
        this.rvVertical.setOnShakeListener(RockerView.DirectionMode.DIRECTION_4_ROTATE_45, this);
        this.rvVertical.setOnAngleChangeListener(this);
        this.rvVertical.setCallBackMode(RockerView.CallBackMode.CALL_BACK_MODE_STATE_DISTANCE_CHANGE);
        this.rvHorizontal.setFixHeight(true);
        this.rvHorizontal.setOnShakeListener(RockerView.DirectionMode.DIRECTION_4_ROTATE_45, this);
        this.rvHorizontal.setOnAngleChangeListener(this);
        this.rvHorizontal.setCallBackMode(RockerView.CallBackMode.CALL_BACK_MODE_STATE_DISTANCE_CHANGE);
        this.rvHorizontal.setIsJohnCustomMode(true);
        this.trackView.setOnTrackListener(this);
        this.layoutPortrait = (LinearLayout) inflate.findViewById(C3197R.id.device_portrait_layout);
        this.layoutBtnPortrait = (LinearLayout) inflate.findViewById(C3197R.id.view_orientation_btn_layout);
        this.btnPortraitBack = (ImageView) inflate.findViewById(C3197R.id.view_portrait_btn_back);
        this.btnPortraitSwitch = (ImageView) inflate.findViewById(C3197R.id.view_portrait_btn_switch);
        this.btnPortraitMedia = (ImageView) inflate.findViewById(C3197R.id.view_portrait_btn_media);
        this.btnPortraitMenu = (ImageView) inflate.findViewById(C3197R.id.view_portrait_btn_menu);
        this.btnPortraitPhoto = (ImageView) inflate.findViewById(C3197R.id.view_portrait_btn_take_photo);
        this.btnPortraitVideo = (ImageView) inflate.findViewById(C3197R.id.view_portrait_btn_record);
        this.btnPortraitScreen = (ImageView) inflate.findViewById(C3197R.id.view_portrait_btn_screen);
        this.btnPortraitGesture = (ImageView) inflate.findViewById(C3197R.id.view_portrait_btn_gesture);
        this.btnPortraitRotate = (ImageView) inflate.findViewById(C3197R.id.view_portrait_btn_rotate);
        this.tvPortraitTime = (TextView) inflate.findViewById(C3197R.id.view_portrait_tv_time);
        this.btnPortraitBack.setOnClickListener(this);
        this.btnPortraitSwitch.setOnClickListener(this);
        this.btnPortraitMedia.setOnClickListener(this);
        this.btnPortraitMenu.setOnClickListener(this);
        this.btnPortraitPhoto.setOnClickListener(this);
        this.btnPortraitVideo.setOnClickListener(this);
        this.btnPortraitScreen.setOnClickListener(this);
        this.btnPortraitGesture.setOnClickListener(this);
        this.btnPortraitRotate.setOnClickListener(this);
        GravityModel gravityModel = new GravityModel(this);
        this.model = gravityModel;
        gravityModel.setOnOperationListener(this);
        this.videoModel = new VideoModel(this);
        this.musicUtils = new MusicUtils(getActivity());
        this.assetManager = getActivity().getAssets();
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() != null) {
            MjpegThread mjpegThread = new MjpegThread(getActivity());
            this.mjpegThread = mjpegThread;
            mjpegThread.setOnMjpegListener(this);
            this.mjpegThread.start();
            initListView();
            setResolution(MainApplication.getInstance().getFakeResolutionNumber());
            this.mjpegView.setVisibility(8);
            this.mjpegView2.setVisibility(8);
            this.mFlyController = new FlyController(this.mHandler);
            if (this.scanFilesHelper == null) {
                this.scanFilesHelper = new ScanFilesHelper(getActivity().getApplicationContext());
            }
        }
    }

    @Override // com.cooingdv.rcufo.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        initStatus();
        startServer();
    }

    private void startServer() {
        SocketClient.getInstance().setOnSocketListener(this.mOnSocketListener);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        cleanStatus();
    }

    public void cleanStatus() {
        if (this.mjpegView.getVisibility() == 0) {
            this.mjpegView.setVisibility(8);
        }
        if (this.mjpegView2.getVisibility() == 0) {
            this.mjpegView2.setVisibility(8);
        }
        if (this.noCardRecording) {
            this.noCardRecording = false;
            stopNoCardRecording();
            TopListViewAdapter topListViewAdapter = this.adapter;
            if (topListViewAdapter != null) {
                topListViewAdapter.setRecordVideo(false);
            }
        }
        if (this.noCardTaking) {
            this.noCardTaking = false;
        }
        FlyController flyController = this.mFlyController;
        if (flyController != null) {
            flyController.setGravitySensor(false);
            this.model.unRegisterListener();
            this.rvHorizontal.setFixHeight(true);
            this.rvHorizontal.setIsGravityMode(false);
            this.btnGravitySensor.setImageResource(C3197R.drawable.drawable_gravity_icon);
        }
        TopListViewAdapter topListViewAdapter2 = this.adapter;
        if (topListViewAdapter2 != null) {
            topListViewAdapter2.notifyDataSetChanged();
        }
        Timer timer = this.gestureTimer;
        if (timer != null) {
            timer.cancel();
            this.gestureTimer = null;
        }
    }

    @Override // com.cooingdv.rcufo.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        if (getActivity() != null && getActivity().getRequestedOrientation() == 1) {
            getActivity().setRequestedOrientation(0);
        }
        if (this.mFlyController.isControlMode()) {
            updateModeUI();
        }
        this.deviceVideoTime = 0;
        MyTimer myTimer = this.myTimer;
        if (myTimer != null) {
            myTimer.stopTimer();
            this.myTimer = null;
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        MjpegThread mjpegThread = this.mjpegThread;
        if (mjpegThread != null) {
            mjpegThread.release();
        }
        ScanFilesHelper scanFilesHelper = this.scanFilesHelper;
        if (scanFilesHelper != null) {
            scanFilesHelper.release();
            this.scanFilesHelper = null;
        }
        GravityModel gravityModel = this.model;
        if (gravityModel != null) {
            gravityModel.unRegisterListener();
        }
        if (this.videoModel.isRecording()) {
            this.videoModel.stopRecorder();
        }
        Timer timer = this.frameTimer;
        if (timer != null) {
            timer.cancel();
            this.frameTimer = null;
        }
        ScreenSensorHelper screenSensorHelper = this.mSensorHelper;
        if (screenSensorHelper != null) {
            screenSensorHelper.disable();
            this.mSensorHelper = null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0232  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onClick(android.view.View r6) {
        /*
            Method dump skipped, instructions count: 800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cooingdv.rcufo.fragment.DeviceBLFragment.onClick(android.view.View):void");
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        FlyController flyController;
        if (this.adapter == null || getActivity() == null) {
            return;
        }
        String str = (String) this.adapter.getItem(i2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.equals(getString(C3197R.string.tab_control_mode))) {
            updateModeUI();
            return;
        }
        if (str.equals(getString(C3197R.string.tab_take_photo))) {
            if (BufChangeHex.isFastDoubleClick(500)) {
                return;
            }
            if (this.noCardTaking) {
                showLongToast(getString(C3197R.string.taking_photo));
                return;
            } else if (!this.noCardRecording) {
                startNoCardTaking();
                return;
            } else {
                showShortToast(C3197R.string.no_card_taking_video_error);
                return;
            }
        }
        if (str.equals(getString(C3197R.string.tab_record_video))) {
            if (BufChangeHex.isFastDoubleClick(1000)) {
                return;
            }
            if (this.noCardRecording) {
                Dbug.m18532e(this.TAG, "停止录制视频");
                stopNoCardRecording();
                return;
            } else {
                if (this.isMusicComposing) {
                    return;
                }
                startNoCardRecording();
                return;
            }
        }
        if (str.equals(getString(C3197R.string.tab_media_library))) {
            if (this.noCardRecording) {
                return;
            }
            stopNoCardRecording();
            Intent intent = new Intent(getActivity(), (Class<?>) BrowseFileActivity.class);
            intent.putExtra(IConstants.KEY_DIR_TYPE, IConstants.VIEW_FRONT);
            startActivity(intent);
            return;
        }
        if (str.equals(getString(C3197R.string.tab_power))) {
            int i3 = this.currPower;
            if (i3 == 4) {
                this.currPower = 9;
            } else if (i3 == 9) {
                this.currPower = 14;
            } else if (i3 == 14) {
                this.currPower = 4;
            }
            this.adapter.setCurrPower(this.currPower);
            this.adapter.notifyDataSetChanged();
            return;
        }
        if (str.equals(getString(C3197R.string.tab_down_menu))) {
            this.adapter.setMenuOpen(!r1.isMenuOpen());
            this.adapter.notifyDataSetChanged();
            if (this.adapter.isMenuOpen()) {
                this.layoutDownMenu.setVisibility(0);
                return;
            } else {
                this.layoutDownMenu.setVisibility(8);
                return;
            }
        }
        if (str.equals(getString(C3197R.string.tab_fixed_height))) {
            if (SocketClient.getInstance().getDeviceType() == 2 || (flyController = this.mFlyController) == null) {
                return;
            }
            flyController.setFixedHeightMode(!flyController.isFixedHeightMode());
            if (this.mFlyController.isFixedHeightMode()) {
                this.rvVertical.setFixHeight(true);
                this.adapter.setFixedHeightMode(true);
                ((ImageView) view).setImageResource(C3197R.drawable.drawable_fixed_height_yellow);
                updateFixHeightUI(true);
                PreferencesHelper.putBooleanValue(getActivity(), IConstants.FIX_HEIGHT_SHARE_KEY, true);
                FlyController flyController2 = this.mFlyController;
                Objects.requireNonNull(flyController2);
                flyController2.setControlAccelerator(128);
            } else {
                this.rvVertical.setFixHeight(false);
                this.adapter.setFixedHeightMode(false);
                ((ImageView) view).setImageResource(C3197R.drawable.drawable_fixed_height);
                updateFixHeightUI(false);
                PreferencesHelper.putBooleanValue(getActivity(), IConstants.FIX_HEIGHT_SHARE_KEY, false);
                this.mFlyController.setControlAccelerator(0);
            }
            this.adapter.notifyDataSetChanged();
            return;
        }
        if (str.equals(getString(C3197R.string.tab_turn_180))) {
            if (!SocketClient.getInstance().isActive()) {
                showShortToast(C3197R.string.connect_device_tip);
                return;
            } else {
                if (this.mjpegView != null) {
                    this.mjpegThread.setTurnBitmap(!r1.getTurnBitmap());
                    PreferencesHelper.putBooleanValue(getActivity(), IConstants.SCREEN_DIRECTION_SHARE_KEY, this.mjpegThread.getTurnBitmap());
                    this.adapter.setTurn180(this.mjpegThread.getTurnBitmap());
                    return;
                }
                return;
            }
        }
        if (str.equals(getString(C3197R.string.tab_camera_switch))) {
            if (SocketClient.getInstance().isActive()) {
                SocketClient.getInstance().switchCamera();
            }
        } else if (str.equals(getString(C3197R.string.tab_turn_back))) {
            getActivity().onBackPressed();
        } else {
            showShortToast(C3197R.string.no_function_tip);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateFixHeightUI(boolean z) {
        if (z) {
            this.btnTakeoff.setVisibility(0);
            this.btnEmergencyStop.setVisibility(0);
            this.btnLand.setVisibility(0);
        } else {
            this.btnTakeoff.setVisibility(8);
            this.btnEmergencyStop.setVisibility(8);
            this.btnLand.setVisibility(8);
        }
    }

    @Override // com.cooingdv.rcufo.libs.RockerView.OnShakeListener
    public void onShakeStart(RockerView rockerView) {
        if (rockerView == this.rvVertical && this.ivLeftBgRocker.getVisibility() != 0) {
            this.ivLeftBgRocker.setVisibility(0);
            this.ivLeftBgRocker.setImageResource(C3197R.mipmap.joystick_limtlinegreen);
        }
        if (rockerView != this.rvHorizontal || this.ivRightBgRocker.getVisibility() == 0) {
            return;
        }
        this.ivRightBgRocker.setVisibility(0);
        this.ivRightBgRocker.setImageResource(C3197R.mipmap.joystick_limtlinegreen);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0177  */
    @Override // com.cooingdv.rcufo.libs.RockerView.OnShakeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMove(com.cooingdv.rcufo.libs.RockerView r18, float r19, float r20, int r21) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cooingdv.rcufo.fragment.DeviceBLFragment.onMove(com.cooingdv.rcufo.libs.RockerView, float, float, int):void");
    }

    private void turn360(int i2, float f2) {
        this.mFlyController.setCircleTurn(this.btnTurn360);
        if (i2 == 1) {
            FlyController flyController = this.mFlyController;
            Objects.requireNonNull(flyController);
            flyController.setControlByte1(f2 <= 0.0f ? 1 : 255);
        } else {
            FlyController flyController2 = this.mFlyController;
            Objects.requireNonNull(flyController2);
            flyController2.setControlByte2(f2 <= 0.0f ? 1 : 255);
        }
        this.mFlyController.setCircleTurnEnd();
    }

    private int getHalfLen() {
        int i2 = this.currPower;
        if (i2 != 9) {
            return i2 != 14 ? 40 : 127;
        }
        return 60;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i2, int i3, Intent intent) {
        if (i2 == 2002 && i3 == -1) {
            this.musicType = intent.getIntExtra("choose", 0);
            this.musicPath = intent.getStringExtra("path");
            this.musicName = intent.getStringExtra("name");
            this.videoModel.setType(this.musicType);
            if (this.musicType == 0) {
                if (this.mFlyController.isMusicMode()) {
                    this.mFlyController.setMusicMode(false);
                    this.btnMusic.setImageResource(C3197R.drawable.drawable_music);
                    this.videoModel.setOnMusicComposeListener(null);
                    this.ivMVMode.setVisibility(8);
                    return;
                }
                return;
            }
            if (!this.mFlyController.isMusicMode()) {
                this.mFlyController.setMusicMode(true);
                this.btnMusic.setImageResource(C3197R.drawable.drawable_music_yellow);
                this.videoModel.setOnMusicComposeListener(this);
                this.ivMVMode.setVisibility(0);
            }
            if (this.musicType == 3 && !TextUtils.isEmpty(this.musicPath)) {
                this.videoModel.setMusicPath(this.musicPath);
                return;
            }
            int i4 = this.musicType;
            if ((i4 == 1 || i4 == 2) && !TextUtils.isEmpty(this.musicName)) {
                this.videoModel.setName(this.musicName);
            }
        }
    }

    @Override // com.cooingdv.rcufo.models.GravityModel.OnOperationListener
    public void onChange(int i2, int i3) {
        if (this.rvHorizontal == null || !this.mFlyController.isControlMode()) {
            return;
        }
        this.rvHorizontal.setPosition(i2, i3);
    }

    private void initListView() {
        int i2;
        if (getActivity() != null) {
            String[] stringArray = getResources().getStringArray(C3197R.array.device_top_list);
            this.topList.clear();
            Collections.addAll(this.topList, stringArray);
            HashMap hashMap = new HashMap();
            Iterator<String> it = this.topList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (!TextUtils.isEmpty(next)) {
                    if (next.equals(getString(C3197R.string.tab_take_photo))) {
                        i2 = C3197R.drawable.drawable_take_photo;
                    } else if (next.equals(getString(C3197R.string.tab_record_video))) {
                        i2 = C3197R.drawable.drawable_video;
                    } else if (next.equals(getString(C3197R.string.tab_power))) {
                        i2 = C3197R.mipmap.icon_power_30;
                    } else if (next.equals(getString(C3197R.string.tab_gravity_sensor))) {
                        i2 = C3197R.drawable.drawable_gravity_icon;
                    } else if (next.equals(getString(C3197R.string.tab_control_mode))) {
                        FlyController flyController = this.mFlyController;
                        i2 = (flyController == null || !flyController.isControlMode()) ? C3197R.mipmap.icon_control_model_off : C3197R.mipmap.icon_control_model_on;
                    } else if (next.equals(getString(C3197R.string.tab_gyroscope_correction))) {
                        i2 = C3197R.drawable.drawable_gyr_icon;
                    } else if (next.equals(getString(C3197R.string.tab_camera_switch))) {
                        i2 = C3197R.drawable.drawable_camera_switch;
                    } else if (next.equals(getString(C3197R.string.tab_turn_180))) {
                        i2 = C3197R.drawable.drawable_turn_screen_icon;
                    } else if (next.equals(getString(C3197R.string.tab_media_library))) {
                        i2 = C3197R.drawable.drawable_icon_media;
                    } else if (next.equals(getString(C3197R.string.tab_down_menu))) {
                        i2 = C3197R.drawable.drawable_down_menu;
                    } else if (next.equals(getString(C3197R.string.tab_fixed_height))) {
                        FlyController flyController2 = this.mFlyController;
                        i2 = (flyController2 == null || !flyController2.isFixedHeightMode()) ? C3197R.drawable.drawable_fixed_height : C3197R.drawable.drawable_fixed_height_yellow;
                    } else {
                        i2 = next.equals(getString(C3197R.string.tab_turn_back)) ? C3197R.mipmap.play_back_icon : -1;
                    }
                    if (i2 != -1) {
                        hashMap.put(next, Integer.valueOf(i2));
                    }
                }
            }
            TopListViewAdapter topListViewAdapter = new TopListViewAdapter(getContext(), this.topList, hashMap);
            this.adapter = topListViewAdapter;
            this.topListView.setAdapter((ListAdapter) topListViewAdapter);
        }
    }

    private void updateAdjustBar(MyScaleView myScaleView, int i2) {
        boolean z = PreferencesHelper.getSharedPreferences(getContext()).getBoolean(IConstants.FINE_TUNE_PARAMS, false);
        if (myScaleView == null || z) {
            return;
        }
        int currentValue = myScaleView.getCurrentValue();
        int maxValue = myScaleView.getMaxValue();
        boolean z2 = true;
        if (i2 != 0) {
            if (i2 == 1 && currentValue < maxValue) {
                currentValue++;
            }
        } else if (currentValue > 0) {
            currentValue--;
        }
        if (currentValue != 12 && currentValue != 0 && currentValue != 24) {
            z2 = false;
        }
        SoundUtils.didiSound(z2, getActivity());
        myScaleView.setCurrentValue(currentValue);
        if (myScaleView == this.horizontalBar) {
            if (currentValue < 12) {
                this.horizontalCurrentValue = -(12 - currentValue);
                return;
            } else if (currentValue > 12) {
                this.horizontalCurrentValue = currentValue - 12;
                return;
            } else {
                this.horizontalCurrentValue = 0;
                return;
            }
        }
        if (myScaleView == this.horizontalCenterBar) {
            if (currentValue < 12) {
                this.horizontalCenterCurrentValue = -(12 - currentValue);
                return;
            } else if (currentValue > 12) {
                this.horizontalCenterCurrentValue = currentValue - 12;
                return;
            } else {
                this.horizontalCenterCurrentValue = 0;
                return;
            }
        }
        if (myScaleView == this.verticalBar) {
            if (currentValue < 12) {
                this.verticalCurrentValue = 12 - currentValue;
            } else if (currentValue > 12) {
                this.verticalCurrentValue = -(currentValue - 12);
            } else {
                this.verticalCurrentValue = 0;
            }
        }
    }

    private void updateModeUI() {
        boolean isControlMode = this.mFlyController.isControlMode();
        this.adapter.setControlMode(!r1.isControlMode());
        this.adapter.notifyDataSetChanged();
        Dbug.m18532e(this.TAG, "isControlMode=" + isControlMode);
        if (!isControlMode) {
            if (this.LayoutControlMode.getVisibility() != 0) {
                this.LayoutControlMode.setVisibility(0);
            }
            if (!this.mFlyController.isFixedHeightMode()) {
                this.rvVertical.setFixHeight(false);
                this.mFlyController.setControlAccelerator(0);
            } else {
                FlyController flyController = this.mFlyController;
                Objects.requireNonNull(flyController);
                flyController.setControlAccelerator(128);
            }
            this.layoutViewMode.setVisibility(0);
            this.mFlyController.setController(true);
            return;
        }
        if (this.LayoutControlMode.getVisibility() != 8) {
            this.LayoutControlMode.setVisibility(8);
        }
        this.layoutViewMode.setVisibility(8);
        ViewPropertyAnimator viewPropertyAnimator = this.animator;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.mFlyController.setController(false);
    }

    /* renamed from: com.cooingdv.rcufo.fragment.DeviceBLFragment$3 */
    class C32283 implements OnSocketListener {
        C32283() {
        }

        @Override // com.cooingdv.rcufo.interfaces.OnSocketListener
        public void onConnected() {
            DeviceBLFragment.this.numPhoto = 0;
            DeviceBLFragment.this.numVideo = 0;
        }

        @Override // com.cooingdv.rcufo.interfaces.OnSocketListener
        public void onVideo(byte[] bArr) {
            if (DeviceBLFragment.this.isSupport) {
                if (DeviceBLFragment.this.noCardTaking) {
                    DeviceBLFragment.this.noCardTaking = false;
                    if (!TextUtils.isEmpty(DeviceBLFragment.this.savePhotoPath) && !TextUtils.isEmpty(DeviceBLFragment.this.savePhotoName)) {
                        DeviceBLFragment.this.mjpegThread.savePicture(DeviceBLFragment.this.savePhotoPath + File.separator + DeviceBLFragment.this.savePhotoName);
                    }
                }
                if (DeviceBLFragment.this.mjpegView.getVisibility() != 0) {
                    DeviceBLFragment.this.mHandler.post(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment$3$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            DeviceBLFragment.C32283.this.m31845lambda$onVideo$0$comcooingdvrcufofragmentDeviceBLFragment$3();
                        }
                    });
                }
                if (DeviceBLFragment.this.isVarMode && DeviceBLFragment.this.mjpegView2.getVisibility() != 0) {
                    DeviceBLFragment.this.mHandler.post(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment$3$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            DeviceBLFragment.C32283.this.m31846lambda$onVideo$1$comcooingdvrcufofragmentDeviceBLFragment$3();
                        }
                    });
                }
                if (DeviceBLFragment.this.mjpegThread != null) {
                    DeviceBLFragment.this.mjpegThread.drawBitmap(bArr);
                }
                if (DeviceBLFragment.this.mFlyController.isGestureMode()) {
                    DeviceBLFragment.this.mVideoData = bArr;
                    DeviceBLFragment.this.gestureRecognitionTimer();
                }
            }
        }

        /* renamed from: lambda$onVideo$0$com-cooingdv-rcufo-fragment-DeviceBLFragment$3, reason: not valid java name */
        /* synthetic */ void m31845lambda$onVideo$0$comcooingdvrcufofragmentDeviceBLFragment$3() {
            DeviceBLFragment.this.mjpegView.setVisibility(0);
            DeviceBLFragment.this.ivBg.setVisibility(8);
        }

        /* renamed from: lambda$onVideo$1$com-cooingdv-rcufo-fragment-DeviceBLFragment$3, reason: not valid java name */
        /* synthetic */ void m31846lambda$onVideo$1$comcooingdvrcufofragmentDeviceBLFragment$3() {
            DeviceBLFragment.this.mjpegView2.setVisibility(0);
            DeviceBLFragment.this.ivBg2.setVisibility(8);
        }

        @Override // com.cooingdv.rcufo.interfaces.OnSocketListener
        public void onReceiver(byte[] bArr) {
            if (bArr.length >= 1) {
                byte b2 = bArr[0];
                if (b2 != 102) {
                    DeviceBLFragment.this.setResolution(b2);
                }
                if (WifiIdUtils.isGL(bArr[0]) && DeviceBLFragment.this.scaleViewLayout1.getVisibility() == 0) {
                    DeviceBLFragment.this.mHandler.post(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            DeviceBLFragment.this.scaleViewLayout1.setVisibility(8);
                            DeviceBLFragment.this.scaleViewLayout2.setVisibility(8);
                            DeviceBLFragment.this.scaleViewLayout3.setVisibility(8);
                            if (DeviceBLFragment.this.mFlyController.isFixedHeightMode()) {
                                return;
                            }
                            DeviceBLFragment.this.mFlyController.setFixedHeightMode(!DeviceBLFragment.this.mFlyController.isFixedHeightMode());
                            if (DeviceBLFragment.this.mFlyController.isFixedHeightMode()) {
                                DeviceBLFragment.this.rvVertical.setFixHeight(true);
                                DeviceBLFragment.this.adapter.setFixedHeightMode(true);
                                DeviceBLFragment.this.adapter.notifyDataSetChanged();
                                DeviceBLFragment.this.updateFixHeightUI(true);
                                PreferencesHelper.putBooleanValue(DeviceBLFragment.this.getActivity(), IConstants.FIX_HEIGHT_SHARE_KEY, true);
                                FlyController flyController = DeviceBLFragment.this.mFlyController;
                                Objects.requireNonNull(DeviceBLFragment.this.mFlyController);
                                flyController.setControlAccelerator(128);
                            }
                        }
                    });
                }
            }
            if (SocketClient.getInstance().getDeviceType() == 2) {
                if (bArr[0] != 102) {
                    if (DeviceBLFragment.this.isTakingControl) {
                        DeviceBLFragment.this.isTakingControl = false;
                        return;
                    }
                    return;
                }
                if (bArr[1] == 0) {
                    int intValue = Integer.valueOf(BufChangeHex.byteToHex(bArr[2]), 16).intValue();
                    int intValue2 = Integer.valueOf(BufChangeHex.byteToHex(bArr[9]), 16).intValue();
                    if (intValue != 1 || intValue2 != 1) {
                        if (DeviceBLFragment.this.isTakingControl) {
                            DeviceBLFragment.this.isTakingControl = false;
                        }
                    } else if (!DeviceBLFragment.this.isTakingControl) {
                        DeviceBLFragment.this.isTakingControl = true;
                        DeviceBLFragment.this.mHandler.post(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment$3$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                DeviceBLFragment.C32283.this.m18521x96b166d7();
                            }
                        });
                    }
                    if (intValue == 2 && intValue2 == 2) {
                        DeviceBLFragment.this.mHandler.post(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment$3$$ExternalSyntheticLambda3
                            @Override // java.lang.Runnable
                            public final void run() {
                                DeviceBLFragment.C32283.this.m18522xd07c08b6();
                            }
                        });
                        return;
                    }
                    return;
                }
                if (bArr.length == 10 || bArr.length == 15) {
                    int intValue3 = Integer.valueOf(BufChangeHex.byteToHex(bArr[4]), 16).intValue();
                    if (intValue3 == 2) {
                        if (!DeviceBLFragment.this.isTakingControl) {
                            DeviceBLFragment.this.isTakingControl = true;
                            DeviceBLFragment.this.mHandler.post(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment$3$$ExternalSyntheticLambda4
                                @Override // java.lang.Runnable
                                public final void run() {
                                    DeviceBLFragment.C32283.this.m18523xa46aa95();
                                }
                            });
                        }
                    } else if (DeviceBLFragment.this.isTakingControl) {
                        DeviceBLFragment.this.isTakingControl = false;
                    }
                    if (intValue3 == 4) {
                        DeviceBLFragment.this.mHandler.post(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment$3$$ExternalSyntheticLambda5
                            @Override // java.lang.Runnable
                            public final void run() {
                                DeviceBLFragment.C32283.this.m18524x44114c74();
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            if (bArr.length > 4) {
                byte b3 = bArr[2];
                if (b3 == 77) {
                    int parseInt = Integer.parseInt(BufChangeHex.byteToHex(bArr[3]), 16);
                    if (parseInt > DeviceBLFragment.this.numPhoto || (DeviceBLFragment.this.numPhoto == 255 && parseInt < DeviceBLFragment.this.numPhoto)) {
                        DeviceBLFragment.this.mHandler.post(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment$3$$ExternalSyntheticLambda6
                            @Override // java.lang.Runnable
                            public final void run() {
                                DeviceBLFragment.C32283.this.m18525x7ddbee53();
                            }
                        });
                        DeviceBLFragment.this.numPhoto = parseInt;
                        SocketClient.getInstance().debugSend(new byte[]{9, 1});
                        return;
                    }
                    return;
                }
                if (b3 == 88) {
                    int parseInt2 = Integer.parseInt(BufChangeHex.byteToHex(bArr[4]), 16);
                    if (parseInt2 > DeviceBLFragment.this.numVideo || (DeviceBLFragment.this.numVideo == 255 && parseInt2 < DeviceBLFragment.this.numVideo)) {
                        DeviceBLFragment.this.mHandler.post(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment$3$$ExternalSyntheticLambda7
                            @Override // java.lang.Runnable
                            public final void run() {
                                DeviceBLFragment.C32283.this.m18526xb7a69032();
                            }
                        });
                        DeviceBLFragment.this.numVideo = parseInt2;
                        SocketClient.getInstance().debugSend(new byte[]{9, 2});
                        return;
                    }
                    return;
                }
                return;
            }
            if (bArr.length >= 3) {
                byte b4 = bArr[2];
                if (b4 == 77) {
                    DeviceBLFragment.this.mHandler.post(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment$3$$ExternalSyntheticLambda8
                        @Override // java.lang.Runnable
                        public final void run() {
                            DeviceBLFragment.C32283.this.m18527xf1713211();
                        }
                    });
                } else if (b4 == 88) {
                    DeviceBLFragment.this.mHandler.post(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment$3$$ExternalSyntheticLambda9
                        @Override // java.lang.Runnable
                        public final void run() {
                            DeviceBLFragment.C32283.this.m18528x2b3bd3f0();
                        }
                    });
                }
            }
        }

        /* renamed from: lambda$onReceiver$2$com-cooingdv-rcufo-fragment-DeviceBLFragment$3 */
        /* synthetic */ void m18521x96b166d7() {
            DeviceBLFragment.this.topListView.performItemClick(DeviceBLFragment.this.topListView.getChildAt(1), 1, DeviceBLFragment.this.topListView.getItemIdAtPosition(1));
        }

        /* renamed from: lambda$onReceiver$3$com-cooingdv-rcufo-fragment-DeviceBLFragment$3 */
        /* synthetic */ void m18522xd07c08b6() {
            DeviceBLFragment.this.topListView.performItemClick(DeviceBLFragment.this.topListView.getChildAt(2), 2, DeviceBLFragment.this.topListView.getItemIdAtPosition(2));
        }

        /* renamed from: lambda$onReceiver$4$com-cooingdv-rcufo-fragment-DeviceBLFragment$3 */
        /* synthetic */ void m18523xa46aa95() {
            DeviceBLFragment.this.topListView.performItemClick(DeviceBLFragment.this.topListView.getChildAt(1), 1, DeviceBLFragment.this.topListView.getItemIdAtPosition(1));
        }

        /* renamed from: lambda$onReceiver$5$com-cooingdv-rcufo-fragment-DeviceBLFragment$3 */
        /* synthetic */ void m18524x44114c74() {
            DeviceBLFragment.this.topListView.performItemClick(DeviceBLFragment.this.topListView.getChildAt(2), 2, DeviceBLFragment.this.topListView.getItemIdAtPosition(2));
        }

        /* renamed from: lambda$onReceiver$6$com-cooingdv-rcufo-fragment-DeviceBLFragment$3 */
        /* synthetic */ void m18525x7ddbee53() {
            DeviceBLFragment.this.topListView.performItemClick(DeviceBLFragment.this.topListView.getChildAt(1), 1, DeviceBLFragment.this.topListView.getItemIdAtPosition(1));
        }

        /* renamed from: lambda$onReceiver$7$com-cooingdv-rcufo-fragment-DeviceBLFragment$3 */
        /* synthetic */ void m18526xb7a69032() {
            DeviceBLFragment.this.topListView.performItemClick(DeviceBLFragment.this.topListView.getChildAt(2), 2, DeviceBLFragment.this.topListView.getItemIdAtPosition(2));
        }

        /* renamed from: lambda$onReceiver$8$com-cooingdv-rcufo-fragment-DeviceBLFragment$3 */
        /* synthetic */ void m18527xf1713211() {
            DeviceBLFragment.this.topListView.performItemClick(DeviceBLFragment.this.topListView.getChildAt(1), 1, DeviceBLFragment.this.topListView.getItemIdAtPosition(1));
        }

        /* renamed from: lambda$onReceiver$9$com-cooingdv-rcufo-fragment-DeviceBLFragment$3 */
        /* synthetic */ void m18528x2b3bd3f0() {
            DeviceBLFragment.this.topListView.performItemClick(DeviceBLFragment.this.topListView.getChildAt(2), 2, DeviceBLFragment.this.topListView.getItemIdAtPosition(2));
        }
    }

    private void showRecordingUI() {
        if (getActivity() != null) {
            if (this.myTimer == null) {
                MyTimer myTimer = new MyTimer(this.mHandler);
                this.myTimer = myTimer;
                myTimer.setTimer(this.deviceVideoTime);
                this.myTimer.start();
            }
            this.tvPortraitTime.setVisibility(0);
        }
    }

    private void HideRecordingUI() {
        if (getActivity() != null) {
            MyTimer myTimer = this.myTimer;
            if (myTimer != null) {
                myTimer.stopTimer();
                this.deviceVideoTime = 0;
                this.myTimer = null;
            }
            this.tvPortraitTime.setText("");
            this.tvPortraitTime.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.noCardRecording) {
            stopNoCardRecording();
        }
        ViewPropertyAnimator viewPropertyAnimator = this.animator;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    private void startNoCardRecording() {
        if (this.mjpegView.getVisibility() != 0) {
            showShortToast(C3197R.string.connect_device_tip);
            return;
        }
        initRecordStreamer(20, this.mjpegThread.getContrastCompressWidth(), this.mjpegThread.getContrastCompressHeight());
        VideoModel videoModel = this.videoModel;
        if (videoModel == null || videoModel.isRecording()) {
            return;
        }
        if ("mounted".equals(Environment.getExternalStorageState())) {
            long sdCardFreeBytes = StorageUtil.getSdCardFreeBytes();
            if (sdCardFreeBytes <= IConstants.MIN_STORAGE_SPACE) {
                showLongToast(C3197R.string.phone_space_inefficient);
                return;
            }
            if (sdCardFreeBytes < this.noCardRecordMax * 31457280) {
                this.noCardRecordMax = (int) (((sdCardFreeBytes / 5) * 4) / 31457280);
            }
            showRecordingUI();
            Dbug.m18532e(this.TAG, "startNoCardRecording startRecording=");
            this.videoModel.startRecorder();
            this.mjpegThread.setModel(this.videoModel);
            this.noCardRecording = true;
            this.adapter.setRecordVideo(true);
            this.adapter.notifyDataSetChanged();
            this.btnPortraitVideo.setImageResource(C3197R.drawable.drawable_video_yellow);
            if (this.mFlyController.isMusicMode()) {
                int i2 = this.musicType;
                if (i2 == 1 || i2 == 2) {
                    this.musicUtils.setComposeMusic(this.assetManager, i2, this.musicName);
                    return;
                } else {
                    if (i2 == 3) {
                        this.musicUtils.setComposeMusic(this.musicPath);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        showLongToast(C3197R.string.not_found_phone_sdcard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopNoCardRecording() {
        if (this.videoModel != null) {
            TopListViewAdapter topListViewAdapter = this.adapter;
            if (topListViewAdapter != null) {
                topListViewAdapter.setRecordVideo(false);
                this.adapter.notifyDataSetChanged();
            }
            this.btnPortraitVideo.setImageResource(C3197R.drawable.drawable_video);
            VideoModel videoModel = this.videoModel;
            if (videoModel != null && videoModel.isRecording()) {
                this.videoModel.stopRecorder();
            }
            this.noCardRecording = false;
        }
        HideRecordingUI();
    }

    private void startNoCardTaking() {
        if (this.mjpegView.getVisibility() != 0) {
            showShortToast(C3197R.string.connect_device_tip);
            return;
        }
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            showLongToast(C3197R.string.not_found_phone_sdcard);
            return;
        }
        if (StorageUtil.getSdCardFreeBytes() <= IConstants.MIN_STORAGE_SPACE) {
            showLongToast(C3197R.string.phone_space_inefficient);
            return;
        }
        String photoPath = AppUtils.getPhotoPath(getActivity());
        if (TextUtils.isEmpty(photoPath)) {
            Dbug.m18532e(this.TAG, "Record dir is null");
            return;
        }
        File file = new File(photoPath);
        if (!file.exists() && !file.mkdir()) {
            throw new IllegalAccessError("Create " + photoPath + " failure.");
        }
        this.savePhotoPath = photoPath;
        this.savePhotoName = "JPG_" + TimeFormater.formatYMD_HMS(System.currentTimeMillis()) + ".jpg";
        SoundUtils.shootSound(getActivity());
        this.noCardTaking = true;
    }

    private void openGesture() {
        FlyController flyController = this.mFlyController;
        if (flyController != null) {
            flyController.setGestureMode(!flyController.isGestureMode());
            if (this.mFlyController.isGestureMode()) {
                this.btnGesture.setImageResource(C3197R.drawable.drawable_gesture_recognition_open);
                this.btnPortraitGesture.setImageResource(C3197R.drawable.drawable_gesture_recognition_open);
                this.layoutVideoView.setVisibility(0);
                return;
            }
            this.btnGesture.setImageResource(C3197R.drawable.drawable_gesture_recognition_close);
            this.btnPortraitGesture.setImageResource(C3197R.drawable.drawable_gesture_recognition_close);
            this.layoutVideoView.setVisibility(8);
            this.mVideoData = null;
            Timer timer = this.gestureTimer;
            if (timer != null) {
                timer.cancel();
                this.gestureTimer = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gestureRecognitionTimer() {
        if (this.gestureTimer == null) {
            Timer timer = new Timer();
            this.gestureTimer = timer;
            timer.schedule(new TimerTask() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment.4
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (DeviceBLFragment.this.mFlyController.isGestureMode()) {
                        String documentsPath = AppUtils.getDocumentsPath(DeviceBLFragment.this.getActivity());
                        if (DeviceBLFragment.this.isRecognition || DeviceBLFragment.this.mVideoData == null || DeviceBLFragment.this.mVideoData.length <= 0 || !BufChangeHex.byte2File(DeviceBLFragment.this.mVideoData, documentsPath, IConstants.GESTRUE_FILE_NAME)) {
                            return;
                        }
                        if (DeviceBLFragment.this.mjpegThread.getTurnBitmap()) {
                            String str = documentsPath + File.separator + IConstants.GESTRUE_FILE_NAME;
                            BitmapUtil.saveBitmap(str, BitmapUtil.rotateBitmap(BitmapUtil.getImage(str, false), -180.0f));
                        }
                        int[] gestureRecognition = RecognitionUtils.gestureRecognition();
                        int i2 = (gestureRecognition == null || gestureRecognition.length <= 0) ? 0 : gestureRecognition[0];
                        if (i2 == 2 || DeviceBLFragment.this.palmCount > 0) {
                            DeviceBLFragment.access$3708(DeviceBLFragment.this);
                        }
                        if (i2 == 1 || (i2 == 2 && DeviceBLFragment.this.palmCount > 1)) {
                            Message obtainMessage = DeviceBLFragment.this.mHandler.obtainMessage();
                            obtainMessage.what = DeviceBLFragment.MSG_GESTURE_TOAST;
                            obtainMessage.obj = gestureRecognition;
                            DeviceBLFragment.this.mHandler.sendMessage(obtainMessage);
                            DeviceBLFragment.this.palmCount = 0;
                        }
                        if (DeviceBLFragment.this.palmCount > 2) {
                            DeviceBLFragment.this.palmCount = 0;
                        }
                        Dbug.m18532e(DeviceBLFragment.this.TAG, "gesture values = " + String.valueOf(i2));
                    }
                }
            }, 1000L, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gestureRecogFrame(int[] iArr) {
        ImageView imageView = new ImageView(getActivity());
        imageView.setImageResource(C3197R.mipmap.gesture_recognition_confirm);
        int width = this.layoutVideoView.getWidth();
        float height = (this.layoutVideoView.getHeight() * 1.0f) / this.mjpegThread.getContrastCompressHeight();
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        imageView.setX((int) (i2 * r1));
        imageView.setY((int) (i3 * height));
        this.layoutVideoView.addView(imageView, (int) (i4 * ((width * 1.0f) / this.mjpegThread.getContrastCompressWidth())), (int) (i5 * height));
    }

    private void initRecordStreamer(int i2, int i3, int i4) {
        String videoPath = AppUtils.getVideoPath(getActivity());
        if (TextUtils.isEmpty(videoPath)) {
            Dbug.m18532e(this.TAG, "Record dir is null");
            return;
        }
        File file = new File(videoPath);
        if (!file.exists() && !file.mkdir()) {
            Dbug.m18532e(this.TAG, "mkdir Record dir failed!");
            return;
        }
        Dbug.m18533i(this.TAG, "initRecordStreamer dirPath = " + videoPath);
        if (this.videoModel != null) {
            this.mjpegThread.setFps(i2);
            int i5 = this.fakeResolutionType;
            if (i5 == 1) {
                i3 = 640;
                i4 = DtbConstants.DEFAULT_PLAYER_HEIGHT;
            } else if (i5 != 3) {
                if (i5 != 4) {
                    i3 = (i5 == 5 || i5 == 6) ? 2048 : 1920;
                }
                i4 = 1080;
            } else {
                i3 = 1280;
                i4 = 720;
            }
            if (this.mjpegThread.isPortrait()) {
                this.videoModel.init(i4, i3, i2);
            } else {
                this.videoModel.init(i3, i4, i2);
            }
            Dbug.m18533i(this.TAG, "video model init : width = " + i3 + ", height = " + i4);
        }
    }

    public void initFixHeight() {
        boolean z = PreferencesHelper.getSharedPreferences(getActivity()).getBoolean(IConstants.FIX_HEIGHT_SHARE_KEY, true);
        FlyController flyController = this.mFlyController;
        if (flyController != null) {
            flyController.setFixedHeightMode(z);
            if (z) {
                this.rvVertical.setFixHeight(true);
                updateFixHeightUI(true);
                FlyController flyController2 = this.mFlyController;
                Objects.requireNonNull(flyController2);
                flyController2.setControlAccelerator(128);
                this.adapter.setFixedHeightMode(true);
                this.adapter.notifyDataSetChanged();
                return;
            }
            this.rvVertical.setFixHeight(false);
            updateFixHeightUI(false);
            this.mFlyController.setControlAccelerator(0);
            this.adapter.setFixedHeightMode(false);
            this.adapter.notifyDataSetChanged();
        }
    }

    public void initScreen() {
        boolean z = PreferencesHelper.getSharedPreferences(getActivity()).getBoolean(IConstants.SCREEN_DIRECTION_SHARE_KEY, false);
        MjpegThread mjpegThread = this.mjpegThread;
        if (mjpegThread != null) {
            mjpegThread.setTurnBitmap(z);
        }
        this.adapter.setTurn180(z);
        this.adapter.notifyDataSetChanged();
        if (this.isVarMode) {
            this.ivBg2.setVisibility(0);
        } else {
            this.mjpegView2.setVisibility(8);
            this.ivBg2.setVisibility(8);
        }
        try {
            if (this.mSensorHelper == null && Settings.System.getInt(getActivity().getContentResolver(), "accelerometer_rotation") == 1) {
                ScreenSensorHelper screenSensorHelper = new ScreenSensorHelper(getActivity());
                this.mSensorHelper = screenSensorHelper;
                screenSensorHelper.enable();
            }
            saveGestureXml();
        } catch (Settings.SettingNotFoundException e2) {
            throw new RuntimeException(e2);
        }
    }

    private void saveGestureXml() {
        new Thread(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment.5
            @Override // java.lang.Runnable
            public void run() {
                StorageUtil.copyFilesFromRaw(DeviceBLFragment.this.getActivity(), C3197R.raw.fist, "fist.xml", AppUtils.getDocumentsPath(DeviceBLFragment.this.getActivity()));
                StorageUtil.copyFilesFromRaw(DeviceBLFragment.this.getActivity(), C3197R.raw.rpalm, "rpalm.xml", AppUtils.getDocumentsPath(DeviceBLFragment.this.getActivity()));
            }
        }).start();
    }

    public void initStatus() {
        initScreen();
        initFixHeight();
    }

    @Override // com.cooingdv.rcufo.libs.TrackView.OnTrackListener
    public void onTrackStart(List<Point> list, List<Point> list2) {
        ImageView imageView = this.air;
        if (imageView != null) {
            imageView.setVisibility(8);
            this.air = null;
        }
        if (list.size() > 2) {
            ImageView imageView2 = new ImageView(getActivity());
            this.air = imageView2;
            imageView2.setImageResource(C3197R.mipmap.aircraft);
            this.airWidth = this.air.getDrawable().getIntrinsicWidth();
            this.airHeight = this.air.getDrawable().getIntrinsicHeight();
            this.air.setX(list.get(0).x - (this.airWidth / 2));
            this.air.setY(list.get(0).y - (this.airHeight / 2));
            this.layoutControlRightDraw.addView(this.air);
            this.animator = this.air.animate();
            startTrackAnimation(list, list2);
        }
    }

    @Override // com.cooingdv.rcufo.libs.TrackView.OnTrackListener
    public void onTrackStop() {
        ViewPropertyAnimator viewPropertyAnimator = this.animator;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    private void startTrackAnimation(List<Point> list, List<Point> list2) {
        this.animator.translationX(list.get(0).x - (this.airWidth / 2)).translationY(list.get(0).y - (this.airHeight / 2)).setInterpolator(new LinearInterpolator()).setDuration(500L).setListener(new TrackAnimationListener(list, list2, this.air, this.trackView, this.airWidth, this.airHeight, this));
    }

    @Override // com.cooingdv.rcufo.tools.TrackAnimationListener.AnimatorTrackListener
    public void trackFly(float f2, float f3) {
        int i2;
        float halfLen = getHalfLen();
        int i3 = (int) ((f2 / 214.0f) * halfLen);
        int i4 = (int) ((f3 / 214.0f) * halfLen);
        int i5 = this.currPower;
        if (i5 == 4) {
            int i6 = i3 + (this.horizontalCenterCurrentValue * 2);
            Objects.requireNonNull(this.mFlyController);
            i3 = i6 + 128;
            i2 = i4 + (this.verticalCurrentValue * 2);
            Objects.requireNonNull(this.mFlyController);
        } else if (i5 == 9) {
            int i7 = i3 + (this.horizontalCenterCurrentValue * 3);
            Objects.requireNonNull(this.mFlyController);
            i3 = i7 + 128;
            i2 = i4 + (this.verticalCurrentValue * 3);
            Objects.requireNonNull(this.mFlyController);
        } else {
            if (i5 == 14) {
                int i8 = i3 + (this.horizontalCenterCurrentValue * 4);
                Objects.requireNonNull(this.mFlyController);
                i3 = i8 + 128;
                i2 = i4 + (this.verticalCurrentValue * 4);
                Objects.requireNonNull(this.mFlyController);
            }
            this.mFlyController.setControlByte1(i3);
            this.mFlyController.setControlByte2(i4);
        }
        i4 = i2 + 128;
        this.mFlyController.setControlByte1(i3);
        this.mFlyController.setControlByte2(i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResolution(int i2) {
        this.isSupport = WifiIdUtils.isPasswordWifi(i2) ? SocketClient.getInstance().isPasswordCorrect() : WifiIdUtils.isSupport(i2);
        this.mApplication.setDeviceUUID(String.valueOf(i2));
        int fakeResolution = WifiIdUtils.getFakeResolution(i2);
        this.fakeResolutionType = fakeResolution;
        if ((fakeResolution == 5 || fakeResolution == 6) && AppUtils.isNotSupport4K()) {
            this.fakeResolutionType = 4;
        }
        MjpegThread mjpegThread = this.mjpegThread;
        if (mjpegThread != null) {
            mjpegThread.setFakeResolution(this.fakeResolutionType);
        }
    }

    @Override // com.cooingdv.rcufo.interfaces.OnMusicComposeListener
    public void onComposeStart() {
        this.isMusicComposing = true;
        this.mHandler.post(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment.6
            @Override // java.lang.Runnable
            public void run() {
                DeviceBLFragment.this.progressBarMusic.setVisibility(0);
            }
        });
    }

    @Override // com.cooingdv.rcufo.interfaces.OnMusicComposeListener
    public void onComposeFinish() {
        this.isMusicComposing = false;
        this.mHandler.post(new Runnable() { // from class: com.cooingdv.rcufo.fragment.DeviceBLFragment.7
            @Override // java.lang.Runnable
            public void run() {
                DeviceBLFragment.this.progressBarMusic.setVisibility(8);
            }
        });
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
        if (i2 <= 1) {
            this.tvScale.setVisibility(4);
            this.lastScaleY = 0.0f;
            this.lastScaleX = 0.0f;
        } else {
            this.tvScale.setVisibility(0);
            this.tvScale.setText(String.valueOf(i2) + "X");
        }
        if (i2 == 50) {
            i2 = 49;
        }
        this.mjpegThread.setFocusScale(i2);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (view.getId() == C3197R.id.device_video_view) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.startX = motionEvent.getX();
                this.startY = motionEvent.getY();
            } else if (action == 1) {
                this.lastScaleX += motionEvent.getX() - this.startX;
                this.lastScaleY += motionEvent.getY() - this.startY;
            } else if (action == 2) {
                this.mjpegThread.setFocusMove((motionEvent.getX() - this.startX) + this.lastScaleX, (motionEvent.getY() - this.startY) + this.lastScaleY);
            }
        }
        return true;
    }

    @Override // com.cooingdv.rcufo.libs.RockerView.OnShakeListener
    public void onFinish(RockerView rockerView) {
        if (rockerView == this.rvVertical && this.ivLeftBgRocker.getVisibility() == 0) {
            this.ivLeftBgRocker.setVisibility(8);
        }
        if (rockerView == this.rvHorizontal && this.ivRightBgRocker.getVisibility() == 0) {
            this.ivRightBgRocker.setVisibility(8);
        }
    }

    @Override // com.cooingdv.rcufo.libs.RockerView.OnAngleChangeListener
    public void angle(RockerView rockerView, double d2) {
        if (rockerView == this.rvVertical) {
            this.ivLeftBgRocker.setRotation(((float) d2) + 90.0f);
        }
        if (rockerView == this.rvHorizontal) {
            this.ivRightBgRocker.setRotation(((float) d2) + 90.0f);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (getActivity() != null) {
            if (getActivity().getRequestedOrientation() == 1) {
                ScreenSensorHelper screenSensorHelper = this.mSensorHelper;
                if (screenSensorHelper != null) {
                    screenSensorHelper.setPortLock(true);
                    this.mSensorHelper.setLandLock(false);
                }
                if (this.mFlyController.isControlMode()) {
                    updateModeUI();
                }
                if (this.isVarMode) {
                    this.isVarMode = false;
                    this.btnVRMode.setImageResource(C3197R.drawable.drawable_vr_yellow);
                    this.mjpegView2.setVisibility(8);
                    this.ivBg2.setVisibility(8);
                    this.mjpegView.setScaleType(ImageView.ScaleType.FIT_XY);
                    if (this.mFlyController.isControlMode()) {
                        this.LayoutControlMode.setVisibility(0);
                    }
                }
                if (this.layoutScaleSeek.getVisibility() == 0) {
                    this.layoutScaleSeek.setVisibility(8);
                    this.btnScale.setImageResource(C3197R.drawable.drawable_scale);
                }
                if (this.mVerticalSeekBar.getProgress() > 1) {
                    this.mVerticalSeekBar.setProgress(0);
                    this.tvScale.setVisibility(4);
                    this.lastScaleY = 0.0f;
                    this.lastScaleX = 0.0f;
                }
                this.topListView.setVisibility(8);
                if (this.adapter.isMenuOpen()) {
                    this.layoutDownMenu.setVisibility(8);
                    this.adapter.setMenuOpen(false);
                    this.adapter.notifyDataSetChanged();
                }
                this.layoutPortrait.setVisibility(0);
                MjpegThread mjpegThread = this.mjpegThread;
                if (mjpegThread != null) {
                    mjpegThread.setPortrait(true);
                    return;
                }
                return;
            }
            ScreenSensorHelper screenSensorHelper2 = this.mSensorHelper;
            if (screenSensorHelper2 != null) {
                screenSensorHelper2.setLandLock(true);
                this.mSensorHelper.setPortLock(false);
            }
            this.layoutPortrait.setVisibility(8);
            this.topListView.setVisibility(0);
            MjpegThread mjpegThread2 = this.mjpegThread;
            if (mjpegThread2 != null) {
                mjpegThread2.setPortrait(false);
            }
        }
    }
}
