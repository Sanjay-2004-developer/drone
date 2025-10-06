package com.cooingdv.rcufo.models;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.util.Log;
import android.view.Surface;
import androidx.work.Data;
import com.amazon.device.ads.DtbConstants;
import com.cooingdv.rcufo.base.BaseFragment;
import com.cooingdv.rcufo.interfaces.OnMusicComposeListener;
import com.cooingdv.rcufo.utils.AppUtils;
import com.cooingdv.rcufo.utils.Dbug;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* loaded from: classes2.dex */
public class VideoModel {
    private BaseFragment context;
    private boolean isRecording;
    private MediaExtractor mAudioExtractor;
    private ByteBuffer[] mDecodeInputBuffer;
    private ByteBuffer[] mDecodeOutputBuffer;
    private MediaCodec mDecoder;
    private ByteBuffer[] mEncodeInputBuffer;
    private ByteBuffer[] mEncodeOutputBuffer;
    private MediaCodec mEncoder;
    private MediaMuxer mMuxer;
    private int mTrackIndex;
    private MediaExtractor mVideoExtractor;
    private MediaCodec mediaCodec;
    private String musicComposeVideoPath;
    private String musicPath;
    private String name;
    private OnMusicComposeListener onMusicComposeListener;
    private int type;
    private String TAG = getClass().getSimpleName();
    private int width = 640;
    private int height = DtbConstants.DEFAULT_PLAYER_HEIGHT;
    private int fps = 20;
    private boolean isYUV420P = false;
    private long frameIndex = 0;
    private int timeoutUSec = 10000;
    private byte[] spsPpsInfo = null;
    private ByteArrayOutputStream baops = new ByteArrayOutputStream();
    private String currentVideoPath = "";
    private boolean isMusicComposeMode = false;
    private int MAX_INPUT_SIZE = Data.MAX_DATA_BYTES;
    private int VIDEO_READ_SAMPLE_SIZE = 524288;
    private int BIT_RATE = 65536;
    private int SAMPLE_RATE = 44100;
    private Long TIMEOUT_US = 1000L;
    private MediaMuxer mMediaMuxer = null;
    private int mAudioTrackIndex = -1;
    private int mVideoTrackIndex = -1;
    private long mMaxTimeStamp = 0;

    public VideoModel(BaseFragment baseFragment) {
        this.context = baseFragment;
    }

    public void setCurrentVideoPath(String str) {
        this.currentVideoPath = str;
    }

    public void setOnMusicComposeListener(OnMusicComposeListener onMusicComposeListener) {
        this.isMusicComposeMode = onMusicComposeListener != null;
        this.onMusicComposeListener = onMusicComposeListener;
    }

    public void setMusicPath(String str) {
        this.musicPath = str;
    }

    public void setType(int i2) {
        this.type = i2;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void init(int i2, int i3, int i4) {
        if (isRecording()) {
            stopRecorder();
        }
        this.width = i2;
        this.height = i3;
        this.fps = i4;
        try {
            if (AppUtils.isSoftEncode(i2)) {
                this.mediaCodec = MediaCodec.createByCodecName("OMX.google.h264.encoder");
                Dbug.m18533i(this.TAG, "use soft encoder");
            } else {
                this.mediaCodec = MediaCodec.createEncoderByType(MimeTypes.VIDEO_H264);
                Dbug.m18533i(this.TAG, "use hard encoder");
            }
            MediaFormat createVideoFormat = MediaFormat.createVideoFormat(MimeTypes.VIDEO_H264, i2, i3);
            createVideoFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, 2000000);
            createVideoFormat.setInteger("frame-rate", i4);
            createVideoFormat.setInteger("color-format", getSupportFormat(MimeTypes.VIDEO_H264));
            createVideoFormat.setInteger("i-frame-interval", 5);
            this.mediaCodec.configure(createVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            this.mediaCodec.start();
            String str = "/REC_" + (System.currentTimeMillis() / 1000) + "_0.mp4";
            String videoPath = AppUtils.getVideoPath(this.context.getActivity());
            File file = new File(videoPath);
            if (!file.exists()) {
                file.mkdirs();
            }
            String str2 = videoPath + str;
            File file2 = new File(str2);
            if (!file2.exists()) {
                file2.createNewFile();
            }
            this.currentVideoPath = str2;
            this.mMuxer = new MediaMuxer(str2, 0);
            this.mTrackIndex = -1;
            this.frameIndex = 0L;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private MediaCodecInfo selectCodec(String str) {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i2 = 0; i2 < codecCount; i2++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
            if (codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equalsIgnoreCase(str)) {
                        return codecInfoAt;
                    }
                }
            }
        }
        return null;
    }

    private int getSupportFormat(String str) {
        MediaCodecInfo selectCodec = selectCodec(str);
        int[] iArr = selectCodec != null ? selectCodec.getCapabilitiesForType(str).colorFormats : null;
        if (iArr == null) {
            return 2135033992;
        }
        for (int i2 : iArr) {
            if (i2 == 21) {
                Log.e("CODELIST", "" + i2);
                return i2;
            }
        }
        for (int i3 : iArr) {
            if (i3 == 19) {
                Log.e("CODELIST", "" + i3);
                this.isYUV420P = true;
                return i3;
            }
        }
        return 2135033992;
    }

    public void startRecorder() {
        this.isRecording = true;
    }

    public int[] bitmap2argb(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        return iArr;
    }

    public boolean isRecording() {
        return this.isRecording;
    }

    public void setYUV420P(boolean z) {
        this.isYUV420P = z;
    }

    public boolean isYUV420P() {
        return this.isYUV420P;
    }

    private long computePresentationTime(long j2, int i2) {
        return ((j2 * 1000000) / i2) + 132;
    }

    public byte[] offerEncoder(byte[] bArr) {
        try {
            ByteBuffer[] inputBuffers = this.mediaCodec.getInputBuffers();
            ByteBuffer[] outputBuffers = this.mediaCodec.getOutputBuffers();
            int dequeueInputBuffer = this.mediaCodec.dequeueInputBuffer(-1L);
            if (dequeueInputBuffer >= 0) {
                long computePresentationTime = computePresentationTime(this.frameIndex, this.fps);
                ByteBuffer byteBuffer = inputBuffers[dequeueInputBuffer];
                byteBuffer.clear();
                byteBuffer.put(bArr, 0, bArr.length);
                this.mediaCodec.queueInputBuffer(dequeueInputBuffer, 0, bArr.length, computePresentationTime, 0);
                this.frameIndex++;
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int dequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, this.timeoutUSec);
            Log.e("outputBufferIndex=", dequeueOutputBuffer + "");
            if (dequeueOutputBuffer == -2) {
                this.mTrackIndex = this.mMuxer.addTrack(this.mediaCodec.getOutputFormat());
                this.mMuxer.start();
            }
            while (dequeueOutputBuffer >= 0) {
                ByteBuffer byteBuffer2 = outputBuffers[dequeueOutputBuffer];
                int i2 = bufferInfo.size;
                byte[] bArr2 = new byte[i2];
                byteBuffer2.get(bArr2);
                if (this.spsPpsInfo == null) {
                    if (ByteBuffer.wrap(bArr2).getInt() != 1) {
                        return null;
                    }
                    byte[] bArr3 = new byte[i2];
                    this.spsPpsInfo = bArr3;
                    System.arraycopy(bArr2, 0, bArr3, 0, i2);
                } else {
                    this.baops.write(bArr2);
                }
                if (bufferInfo.size != 0) {
                    byteBuffer2.position(bufferInfo.offset);
                    byteBuffer2.limit(bufferInfo.offset + bufferInfo.size);
                    this.mMuxer.writeSampleData(this.mTrackIndex, byteBuffer2, bufferInfo);
                }
                this.mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                dequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, this.timeoutUSec);
            }
            byte[] byteArray = this.baops.toByteArray();
            if (byteArray.length > 5 && byteArray[4] == 101) {
                this.baops.reset();
                this.baops.write(this.spsPpsInfo);
                this.baops.write(byteArray);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        byte[] byteArray2 = this.baops.toByteArray();
        this.baops.reset();
        return byteArray2;
    }

    private void YUV420SP2YUV420(byte[] bArr, byte[] bArr2, int i2, int i3) {
        int i4;
        if (bArr == null) {
            return;
        }
        int i5 = i2 * i3;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            bArr2[i7] = bArr[i7];
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i4 = i5 / 2;
            if (i8 >= i4) {
                break;
            }
            bArr2[i9 + i5] = bArr[i8 + i5];
            i9++;
            i8 += 2;
        }
        for (int i10 = 1; i10 < i4; i10 += 2) {
            bArr2[((i5 * 5) / 4) + i6] = bArr[i10 + i5];
            i6++;
        }
    }

    public void encodeYUV420SP(byte[] bArr, byte[] bArr2, int[] iArr, int i2, int i3) {
        int i4 = i2 * i3;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            while (i8 < i2) {
                int i9 = iArr[i5];
                int i10 = (16711680 & i9) >> 16;
                int i11 = (65280 & i9) >> 8;
                int i12 = 255;
                int i13 = i9 & 255;
                int i14 = (((((i10 * 66) + (i11 * 129)) + (i13 * 25)) + 128) >> 8) + 16;
                int i15 = (((((i10 * (-38)) - (i11 * 74)) + (i13 * 112)) + 128) >> 8) + 128;
                int i16 = (((((i10 * 112) - (i11 * 94)) - (i13 * 18)) + 128) >> 8) + 128;
                int i17 = i6 + 1;
                if (i14 < 0) {
                    i14 = 0;
                } else if (i14 > 255) {
                    i14 = 255;
                }
                bArr[i6] = (byte) i14;
                if (i7 % 2 == 0 && i5 % 2 == 0) {
                    int i18 = i4 + 1;
                    if (i15 < 0) {
                        i15 = 0;
                    } else if (i15 > 255) {
                        i15 = 255;
                    }
                    bArr[i4] = (byte) i15;
                    i4 = i18 + 1;
                    if (i16 < 0) {
                        i12 = 0;
                    } else if (i16 <= 255) {
                        i12 = i16;
                    }
                    bArr[i18] = (byte) i12;
                }
                i5++;
                i8++;
                i6 = i17;
            }
        }
        if (this.isYUV420P) {
            YUV420SP2YUV420(bArr, bArr2, i2, i3);
        }
    }

    public void close() {
        try {
            this.mediaCodec.stop();
            this.mediaCodec.release();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void stopRecorder() {
        this.isRecording = false;
        try {
            close();
            MediaMuxer mediaMuxer = this.mMuxer;
            if (mediaMuxer != null) {
                mediaMuxer.stop();
                this.mMuxer.release();
                this.mMuxer = null;
            }
            this.frameIndex = 0L;
            if (!this.isMusicComposeMode) {
                updateGallery();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        startCompose();
    }

    public void startCompose() {
        if (this.isMusicComposeMode) {
            this.mVideoExtractor = new MediaExtractor();
            this.mAudioExtractor = new MediaExtractor();
            new Thread(new Runnable() { // from class: com.cooingdv.rcufo.models.VideoModel.1
                @Override // java.lang.Runnable
                public void run() {
                    VideoModel.this.start();
                }
            }).start();
        }
    }

    public void start() {
        OnMusicComposeListener onMusicComposeListener = this.onMusicComposeListener;
        if (onMusicComposeListener != null) {
            onMusicComposeListener.onComposeStart();
        }
        boolean initDecodeAudio = initDecodeAudio();
        boolean initEncodeAudio = initEncodeAudio();
        boolean initMuxer = initMuxer();
        if (initMuxer) {
            if (handleTrack(this.mMediaMuxer, this.mVideoTrackIndex, this.mVideoExtractor)) {
                decodeInputBuffer();
            } else {
                Dbug.m18532e(this.TAG, "handlerTrack is fail!");
            }
        }
        Dbug.m18532e(this.TAG, "init message :initDecodeAudio = " + initDecodeAudio + "initEncodeAudio = " + initEncodeAudio + "initMuxer" + initMuxer);
        closeCompose();
        File file = new File(this.currentVideoPath);
        if (file.exists()) {
            file.delete();
        }
        this.currentVideoPath = this.musicComposeVideoPath;
        updateGallery();
        OnMusicComposeListener onMusicComposeListener2 = this.onMusicComposeListener;
        if (onMusicComposeListener2 != null) {
            onMusicComposeListener2.onComposeFinish();
        }
    }

    private void closeCompose() {
        try {
            MediaMuxer mediaMuxer = this.mMediaMuxer;
            if (mediaMuxer != null) {
                mediaMuxer.stop();
                this.mMediaMuxer.release();
                this.mMediaMuxer = null;
            }
            this.mAudioExtractor.release();
            this.mAudioExtractor = null;
            this.mVideoExtractor.release();
            this.mVideoExtractor = null;
            this.mDecoder.stop();
            this.mDecoder.release();
            this.mEncoder.stop();
            this.mEncoder.release();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private boolean initMuxer() {
        MediaFormat mediaFormat;
        MediaCodec mediaCodec;
        try {
            mediaFormat = getMediaFormat(this.mVideoExtractor, MimeTypes.VIDEO_H264, 3, this.currentVideoPath);
        } catch (IOException e2) {
            e2.printStackTrace();
            this.mMediaMuxer = null;
        }
        if (mediaFormat != null) {
            this.musicComposeVideoPath = AppUtils.getVideoPath(this.context.getActivity()) + ("/REC_" + (System.currentTimeMillis() / 1000) + "_0.mp4");
            MediaMuxer mediaMuxer = new MediaMuxer(this.musicComposeVideoPath, 0);
            this.mMediaMuxer = mediaMuxer;
            this.mVideoTrackIndex = mediaMuxer.addTrack(mediaFormat);
            Dbug.m18532e(this.TAG, " video long is : " + mediaFormat.getLong("durationUs"));
            this.mMaxTimeStamp = mediaFormat.getLong("durationUs");
            if (this.mDecoder != null && (mediaCodec = this.mEncoder) != null) {
                this.mAudioTrackIndex = this.mMediaMuxer.addTrack(mediaCodec.getOutputFormat());
                this.mMediaMuxer.start();
                return true;
            }
            return false;
        }
        Dbug.m18532e(this.TAG, "mVideoFormat = null");
        return false;
    }

    private void decodeOutputBuffer() {
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int dequeueOutputBuffer = this.mDecoder.dequeueOutputBuffer(bufferInfo, -1L);
        if (dequeueOutputBuffer >= 0) {
            int i2 = bufferInfo.size;
            byte[] bArr = new byte[i2];
            this.mDecodeOutputBuffer[dequeueOutputBuffer].position(bufferInfo.offset);
            this.mDecodeOutputBuffer[dequeueOutputBuffer].limit(bufferInfo.offset + bufferInfo.size);
            this.mDecodeOutputBuffer[dequeueOutputBuffer].get(bArr);
            this.mDecodeOutputBuffer[dequeueOutputBuffer].clear();
            this.mDecoder.releaseOutputBuffer(dequeueOutputBuffer, false);
            if (i2 > 0) {
                encodeData(bArr, bufferInfo.presentationTimeUs);
            }
        }
    }

    private synchronized void encodeData(byte[] bArr, long j2) {
        int dequeueInputBuffer = this.mEncoder.dequeueInputBuffer(-1L);
        if (dequeueInputBuffer >= 0) {
            ByteBuffer byteBuffer = this.mEncodeInputBuffer[dequeueInputBuffer];
            byteBuffer.clear();
            byteBuffer.put(bArr);
            this.mEncoder.queueInputBuffer(dequeueInputBuffer, 0, bArr.length, j2, 0);
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int dequeueOutputBuffer = this.mEncoder.dequeueOutputBuffer(bufferInfo, 0L);
        while (dequeueOutputBuffer >= 0) {
            int i2 = bufferInfo.size;
            ByteBuffer byteBuffer2 = this.mEncodeOutputBuffer[dequeueOutputBuffer];
            byteBuffer2.position(bufferInfo.offset);
            byteBuffer2.limit(bufferInfo.offset + i2);
            this.mMediaMuxer.writeSampleData(this.mAudioTrackIndex, byteBuffer2, bufferInfo);
            this.mEncoder.releaseOutputBuffer(dequeueOutputBuffer, false);
            dequeueOutputBuffer = this.mEncoder.dequeueOutputBuffer(bufferInfo, 0L);
        }
    }

    private void decodeInputBuffer() {
        while (true) {
            int dequeueInputBuffer = this.mDecoder.dequeueInputBuffer(this.TIMEOUT_US.longValue());
            if (dequeueInputBuffer >= 0) {
                this.mDecodeInputBuffer[dequeueInputBuffer].clear();
                long sampleTime = this.mAudioExtractor.getSampleTime();
                int readSampleData = this.mAudioExtractor.readSampleData(this.mDecodeInputBuffer[dequeueInputBuffer], 0);
                if (readSampleData <= 0) {
                    continue;
                } else {
                    if (sampleTime > this.mMaxTimeStamp) {
                        return;
                    }
                    this.mDecoder.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, sampleTime, 0);
                    this.mAudioExtractor.advance();
                    decodeOutputBuffer();
                }
            }
        }
    }

    private boolean initEncodeAudio() {
        try {
            this.mEncoder = MediaCodec.createByCodecName("OMX.google.aac.encoder");
            MediaFormat createAudioFormat = MediaFormat.createAudioFormat(MimeTypes.AUDIO_AAC, this.SAMPLE_RATE, 2);
            createAudioFormat.setInteger("aac-profile", 2);
            createAudioFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, this.BIT_RATE);
            createAudioFormat.setInteger("max-input-size", this.MAX_INPUT_SIZE);
            this.mEncoder.configure(createAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            this.mEncoder.start();
            this.mEncodeInputBuffer = this.mEncoder.getInputBuffers();
            this.mEncodeOutputBuffer = this.mEncoder.getOutputBuffers();
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            Log.e(this.TAG, "initEncodeAudio---" + e2.getMessage());
            return false;
        }
    }

    private boolean initDecodeAudio() {
        try {
            MediaFormat mediaFormat = getMediaFormat(this.mAudioExtractor, "audio/", this.type, this.musicPath);
            String string = mediaFormat.getString(IMediaFormat.KEY_MIME);
            Log.e(this.TAG, "设置decoder的音频格式是：" + string);
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(string);
            this.mDecoder = createDecoderByType;
            createDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
            this.mDecoder.start();
            this.mDecodeInputBuffer = this.mDecoder.getInputBuffers();
            this.mDecodeOutputBuffer = this.mDecoder.getOutputBuffers();
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            Log.e(this.TAG, "initDecodeAudio---" + e2.getMessage());
            return false;
        }
    }

    private boolean handleTrack(MediaMuxer mediaMuxer, int i2, MediaExtractor mediaExtractor) {
        if (mediaMuxer == null || i2 < 0 || mediaExtractor == null) {
            return false;
        }
        ByteBuffer allocate = ByteBuffer.allocate(this.VIDEO_READ_SAMPLE_SIZE);
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        while (true) {
            int readSampleData = mediaExtractor.readSampleData(allocate, 0);
            if (readSampleData <= 0) {
                return true;
            }
            bufferInfo.offset = 0;
            bufferInfo.size = readSampleData;
            bufferInfo.flags = mediaExtractor.getSampleFlags();
            bufferInfo.presentationTimeUs = mediaExtractor.getSampleTime();
            if (this.mMaxTimeStamp < bufferInfo.presentationTimeUs) {
                return true;
            }
            mediaExtractor.advance();
            mediaMuxer.writeSampleData(i2, allocate, bufferInfo);
        }
    }

    private MediaFormat getMediaFormat(MediaExtractor mediaExtractor, String str, int i2, String str2) {
        try {
            if (i2 == 3) {
                mediaExtractor.setDataSource(str2);
            } else {
                AssetFileDescriptor openFd = this.context.getActivity().getAssets().openFd("music/" + this.name);
                mediaExtractor.setDataSource(openFd.getFileDescriptor(), openFd.getStartOffset(), openFd.getLength());
            }
            for (int i3 = 0; i3 < mediaExtractor.getTrackCount(); i3++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i3);
                if (trackFormat.getString(IMediaFormat.KEY_MIME).startsWith(str)) {
                    mediaExtractor.selectTrack(i3);
                    return trackFormat;
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        Dbug.m18532e(this.TAG, "return null");
        return null;
    }

    private void updateGallery() {
        if (this.currentVideoPath.isEmpty()) {
            return;
        }
        File file = new File(this.currentVideoPath);
        if (file.exists()) {
            AppUtils.mediaScanVideo(this.context.getActivity(), file);
        }
    }
}
