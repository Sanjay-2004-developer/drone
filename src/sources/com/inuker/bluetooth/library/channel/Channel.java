package com.inuker.bluetooth.library.channel;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import com.inuker.bluetooth.library.BluetoothContext;
import com.inuker.bluetooth.library.channel.Timer;
import com.inuker.bluetooth.library.channel.packet.ACKPacket;
import com.inuker.bluetooth.library.channel.packet.CTRPacket;
import com.inuker.bluetooth.library.channel.packet.DataPacket;
import com.inuker.bluetooth.library.channel.packet.Packet;
import com.inuker.bluetooth.library.utils.BluetoothLog;
import com.inuker.bluetooth.library.utils.ByteUtils;
import com.inuker.bluetooth.library.utils.proxy.ProxyBulk;
import com.inuker.bluetooth.library.utils.proxy.ProxyInterceptor;
import com.inuker.bluetooth.library.utils.proxy.ProxyUtils;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.TimeoutException;

/* loaded from: classes3.dex */
public abstract class Channel implements IChannel, ProxyInterceptor {
    private static final int MSG_WRITE_CALLBACK = 1;
    private static final long TIMEOUT = 5000;
    private static final String TIMER_EXCEPTION = "exception";
    private final ChannelStateBlock[] STATE_MACHINE;
    private byte[] mBytesToWrite;
    private final Handler.Callback mCallback;
    private IChannel mChannel;
    private ChannelCallback mChannelCallback;
    private final IChannel mChannelImpl;
    private ChannelState mCurrentState = ChannelState.IDLE;
    private int mCurrentSync;
    private int mFrameCount;
    private int mLastSync;
    private SparseArray<Packet> mPacketRecv;
    private final IChannelStateHandler mRecvACKHandler;
    private final IChannelStateHandler mRecvCTRHandler;
    private final IChannelStateHandler mRecvDataHandler;
    private final IChannelStateHandler mSyncPacketHandler;
    private final Timer.TimerCallback mTimeoutHandler;
    private int mTotalBytes;
    private final IChannelStateHandler mWaitStartACKHandler;
    private Handler mWorkerHandler;

    public Channel() {
        IChannelStateHandler iChannelStateHandler = new IChannelStateHandler() { // from class: com.inuker.bluetooth.library.channel.Channel.1
            @Override // com.inuker.bluetooth.library.channel.IChannelStateHandler
            public void handleState(Object... objArr) {
                Channel.this.assertRuntime(false);
                DataPacket dataPacket = (DataPacket) objArr[0];
                if (dataPacket.getSeq() == Channel.this.mCurrentSync) {
                    if (!Channel.this.onDataPacketRecvd(dataPacket)) {
                        BluetoothLog.m20504w(String.format("sync packet repeated!!", new Object[0]));
                        return;
                    }
                    Channel channel = Channel.this;
                    channel.mLastSync = channel.mCurrentSync;
                    Channel.this.mCurrentSync = 0;
                    Channel.this.startSyncPacket();
                    return;
                }
                BluetoothLog.m20504w(String.format("sync packet not matched!!", new Object[0]));
            }
        };
        this.mSyncPacketHandler = iChannelStateHandler;
        IChannelStateHandler iChannelStateHandler2 = new IChannelStateHandler() { // from class: com.inuker.bluetooth.library.channel.Channel.2
            @Override // com.inuker.bluetooth.library.channel.IChannelStateHandler
            public void handleState(Object... objArr) {
                Channel.this.assertRuntime(false);
                DataPacket dataPacket = (DataPacket) objArr[0];
                if (Channel.this.onDataPacketRecvd(dataPacket)) {
                    if (dataPacket.getSeq() == Channel.this.mFrameCount) {
                        Channel.this.startSyncPacket();
                        return;
                    } else {
                        Channel.this.startTimer(5000L, new Timer.TimerCallback("WaitData") { // from class: com.inuker.bluetooth.library.channel.Channel.2.1
                            @Override // com.inuker.bluetooth.library.channel.Timer.TimerCallback
                            public void onTimerCallback() {
                                Channel.this.startSyncPacket();
                            }
                        });
                        return;
                    }
                }
                BluetoothLog.m20504w(String.format("dataPacket repeated!!", new Object[0]));
            }
        };
        this.mRecvDataHandler = iChannelStateHandler2;
        IChannelStateHandler iChannelStateHandler3 = new IChannelStateHandler() { // from class: com.inuker.bluetooth.library.channel.Channel.3
            @Override // com.inuker.bluetooth.library.channel.IChannelStateHandler
            public void handleState(Object... objArr) {
                Channel.this.assertRuntime(false);
                CTRPacket cTRPacket = (CTRPacket) objArr[0];
                Channel.this.mFrameCount = cTRPacket.getFrameCount();
                ACKPacket aCKPacket = new ACKPacket(1);
                Channel.this.setCurrentState(ChannelState.READY);
                Channel.this.performWrite(aCKPacket, new ChannelCallback() { // from class: com.inuker.bluetooth.library.channel.Channel.3.1
                    @Override // com.inuker.bluetooth.library.channel.ChannelCallback
                    public void onCallback(int i2) {
                        Channel.this.assertRuntime(false);
                        if (i2 == 0) {
                            Channel.this.setCurrentState(ChannelState.READING);
                            Channel.this.startTimer();
                        } else {
                            Channel.this.resetChannelStatus();
                        }
                    }
                });
            }
        };
        this.mRecvCTRHandler = iChannelStateHandler3;
        IChannelStateHandler iChannelStateHandler4 = new IChannelStateHandler() { // from class: com.inuker.bluetooth.library.channel.Channel.4
            @Override // com.inuker.bluetooth.library.channel.IChannelStateHandler
            public void handleState(Object... objArr) {
                Channel.this.assertRuntime(false);
                Channel.this.setCurrentState(ChannelState.WAIT_START_ACK);
                Channel.this.startTimer();
            }
        };
        this.mWaitStartACKHandler = iChannelStateHandler4;
        this.mTimeoutHandler = new Timer.TimerCallback(getClass().getSimpleName()) { // from class: com.inuker.bluetooth.library.channel.Channel.5
            @Override // com.inuker.bluetooth.library.channel.Timer.TimerCallback
            public void onTimerCallback() {
                Channel.this.assertRuntime(false);
                Channel.this.onSendCallback(-2);
                Channel.this.resetChannelStatus();
            }
        };
        IChannelStateHandler iChannelStateHandler5 = new IChannelStateHandler() { // from class: com.inuker.bluetooth.library.channel.Channel.6
            @Override // com.inuker.bluetooth.library.channel.IChannelStateHandler
            public void handleState(Object... objArr) {
                Channel.this.assertRuntime(false);
                ACKPacket aCKPacket = (ACKPacket) objArr[0];
                int status = aCKPacket.getStatus();
                if (status == 0) {
                    Channel.this.onSendCallback(0);
                    Channel.this.resetChannelStatus();
                    return;
                }
                if (status == 1) {
                    Channel.this.stopTimer();
                    Channel.this.setCurrentState(ChannelState.WRITING);
                    Channel.this.sendDataPacket(0, true);
                } else {
                    if (status != 5) {
                        Channel.this.onSendCallback(-1);
                        Channel.this.resetChannelStatus();
                        return;
                    }
                    int seq = aCKPacket.getSeq();
                    if (seq < 1 || seq > Channel.this.mFrameCount) {
                        return;
                    }
                    Channel.this.sendDataPacket(seq - 1, false);
                    Channel.this.startTimer();
                }
            }
        };
        this.mRecvACKHandler = iChannelStateHandler5;
        this.STATE_MACHINE = new ChannelStateBlock[]{new ChannelStateBlock(ChannelState.READY, ChannelEvent.SEND_CTR, iChannelStateHandler4), new ChannelStateBlock(ChannelState.WAIT_START_ACK, ChannelEvent.RECV_ACK, iChannelStateHandler5), new ChannelStateBlock(ChannelState.SYNC, ChannelEvent.RECV_ACK, iChannelStateHandler5), new ChannelStateBlock(ChannelState.IDLE, ChannelEvent.RECV_CTR, iChannelStateHandler3), new ChannelStateBlock(ChannelState.READING, ChannelEvent.RECV_DATA, iChannelStateHandler2), new ChannelStateBlock(ChannelState.SYNC_ACK, ChannelEvent.RECV_DATA, iChannelStateHandler)};
        IChannel iChannel = new IChannel() { // from class: com.inuker.bluetooth.library.channel.Channel.12
            @Override // com.inuker.bluetooth.library.channel.IChannel
            public void write(byte[] bArr, ChannelCallback channelCallback) {
                throw new UnsupportedOperationException();
            }

            @Override // com.inuker.bluetooth.library.channel.IChannel
            public void onRead(byte[] bArr) {
                Channel.this.performOnRead(bArr);
            }

            @Override // com.inuker.bluetooth.library.channel.IChannel
            public void onRecv(byte[] bArr) {
                throw new UnsupportedOperationException();
            }

            @Override // com.inuker.bluetooth.library.channel.IChannel
            public void send(byte[] bArr, ChannelCallback channelCallback) {
                Channel.this.performSend(bArr, channelCallback);
            }
        };
        this.mChannelImpl = iChannel;
        Handler.Callback callback = new Handler.Callback() { // from class: com.inuker.bluetooth.library.channel.Channel.13
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == 1) {
                    ((ChannelCallback) message.obj).onCallback(message.arg1);
                    return false;
                }
                ProxyBulk.safeInvoke(message.obj);
                return false;
            }
        };
        this.mCallback = callback;
        this.mPacketRecv = new SparseArray<>();
        this.mChannel = (IChannel) ProxyUtils.getProxy(iChannel, this);
        HandlerThread handlerThread = new HandlerThread(getClass().getSimpleName());
        handlerThread.start();
        this.mWorkerHandler = new Handler(handlerThread.getLooper(), callback);
    }

    @Override // com.inuker.bluetooth.library.channel.IChannel
    public final void onRead(byte[] bArr) {
        this.mChannel.onRead(bArr);
    }

    @Override // com.inuker.bluetooth.library.channel.IChannel
    public final void send(byte[] bArr, ChannelCallback channelCallback) {
        BluetoothLog.m20500e(String.format(">>> send %s", new String(bArr)));
        this.mChannel.send(bArr, channelCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performWrite(Packet packet, final ChannelCallback channelCallback) {
        assertRuntime(false);
        if (channelCallback == null) {
            throw new NullPointerException("callback can't be null");
        }
        if (!isTimerOn()) {
            startExceptionTimer();
        }
        final byte[] bytes = packet.toBytes();
        BluetoothLog.m20504w(String.format("%s: %s", getLogTag(), packet));
        BluetoothContext.post(new Runnable() { // from class: com.inuker.bluetooth.library.channel.Channel.7
            @Override // java.lang.Runnable
            public void run() {
                Channel channel = Channel.this;
                channel.write(bytes, channel.new WriteCallback(channelCallback));
            }
        });
    }

    private class WriteCallback implements ChannelCallback {
        ChannelCallback callback;

        WriteCallback(ChannelCallback channelCallback) {
            this.callback = channelCallback;
        }

        @Override // com.inuker.bluetooth.library.channel.ChannelCallback
        public void onCallback(int i2) {
            if (Channel.this.isExceptionTimerOn()) {
                Channel.this.stopTimer();
            }
            Channel.this.mWorkerHandler.obtainMessage(1, i2, 0, this.callback).sendToTarget();
        }
    }

    private void sendStartFlowPacket() {
        assertRuntime(false);
        performWrite(new CTRPacket(this.mFrameCount), new ChannelCallback() { // from class: com.inuker.bluetooth.library.channel.Channel.8
            @Override // com.inuker.bluetooth.library.channel.ChannelCallback
            public void onCallback(int i2) {
                Channel.this.assertRuntime(false);
                if (i2 == 0) {
                    Channel.this.onPostState(ChannelEvent.SEND_CTR, new Object[0]);
                } else {
                    Channel.this.onSendCallback(-1);
                    Channel.this.resetChannelStatus();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSendCallback(int i2) {
        assertRuntime(false);
        BluetoothLog.m20503v(String.format("%s: code = %d", getLogTag(), Integer.valueOf(i2)));
        ChannelCallback channelCallback = this.mChannelCallback;
        if (channelCallback != null) {
            channelCallback.onCallback(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean onDataPacketRecvd(DataPacket dataPacket) {
        assertRuntime(false);
        if (this.mPacketRecv.get(dataPacket.getSeq()) != null) {
            return false;
        }
        if (dataPacket.getSeq() == this.mFrameCount) {
            dataPacket.setLastFrame();
        }
        this.mPacketRecv.put(dataPacket.getSeq(), dataPacket);
        this.mTotalBytes += dataPacket.getDataLength();
        stopTimer();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSyncPacket() {
        assertRuntime(false);
        BluetoothLog.m20503v(getLogTag());
        startTimer();
        setCurrentState(ChannelState.SYNC);
        if (syncLostPacket()) {
            return;
        }
        final byte[] totalRecvdBytes = getTotalRecvdBytes();
        if (!ByteUtils.isEmpty(totalRecvdBytes)) {
            performWrite(new ACKPacket(0), new ChannelCallback() { // from class: com.inuker.bluetooth.library.channel.Channel.9
                @Override // com.inuker.bluetooth.library.channel.ChannelCallback
                public void onCallback(int i2) {
                    Channel.this.assertRuntime(false);
                    Channel.this.resetChannelStatus();
                    if (i2 == 0) {
                        Channel.this.dispatchOnReceive(totalRecvdBytes);
                    }
                }
            });
        } else {
            resetChannelStatus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchOnReceive(byte[] bArr) {
        BluetoothLog.m20500e(String.format(">>> receive: %s", new String(bArr)));
        BluetoothContext.post(new RecvCallback(bArr));
    }

    private class RecvCallback implements Runnable {
        private byte[] bytes;

        RecvCallback(byte[] bArr) {
            this.bytes = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            Channel.this.onRecv(this.bytes);
        }
    }

    private byte[] getTotalRecvdBytes() {
        assertRuntime(false);
        if (this.mPacketRecv.size() != this.mFrameCount) {
            throw new IllegalStateException();
        }
        BluetoothLog.m20503v(String.format("%s: totalBytes = %d", getLogTag(), Integer.valueOf(this.mTotalBytes)));
        ByteBuffer allocate = ByteBuffer.allocate(this.mTotalBytes);
        for (int i2 = 1; i2 <= this.mFrameCount; i2++) {
            DataPacket dataPacket = (DataPacket) this.mPacketRecv.get(i2);
            dataPacket.fillByteBuffer(allocate);
            if (i2 == this.mFrameCount && !checkCRC(allocate.array(), dataPacket.getCrc())) {
                BluetoothLog.m20500e(String.format("check crc failed!!", new Object[0]));
                return ByteUtils.EMPTY_BYTES;
            }
        }
        return allocate.array();
    }

    private boolean syncLostPacket() {
        assertRuntime(false);
        BluetoothLog.m20503v(getLogTag());
        int i2 = this.mLastSync + 1;
        while (i2 <= this.mFrameCount && this.mPacketRecv.get(i2) != null) {
            i2++;
        }
        if (i2 > this.mFrameCount) {
            return false;
        }
        this.mCurrentSync = i2;
        performWrite(new ACKPacket(5, i2), new ChannelCallback() { // from class: com.inuker.bluetooth.library.channel.Channel.10
            @Override // com.inuker.bluetooth.library.channel.ChannelCallback
            public void onCallback(int i3) {
                Channel.this.assertRuntime(false);
                if (i3 == 0) {
                    Channel.this.setCurrentState(ChannelState.SYNC_ACK);
                    Channel.this.startTimer();
                } else {
                    Channel.this.resetChannelStatus();
                }
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetChannelStatus() {
        assertRuntime(false);
        BluetoothLog.m20503v(getLogTag());
        stopTimer();
        setCurrentState(ChannelState.IDLE);
        this.mBytesToWrite = null;
        this.mFrameCount = 0;
        this.mChannelCallback = null;
        this.mPacketRecv.clear();
        this.mCurrentSync = 0;
        this.mLastSync = 0;
        this.mTotalBytes = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendDataPacket(final int i2, final boolean z) {
        assertRuntime(false);
        if (i2 >= this.mFrameCount) {
            BluetoothLog.m20503v(String.format("%s: all packets sended!!", getLogTag()));
            setCurrentState(ChannelState.SYNC);
            startTimer(MBInterstitialActivity.WEB_LOAD_TIME);
        } else {
            int i3 = i2 + 1;
            BluetoothLog.m20503v(String.format("%s: index = %d, looped = %b", getLogTag(), Integer.valueOf(i3), Boolean.valueOf(z)));
            performWrite(new DataPacket(i3, this.mBytesToWrite, i2 * 18, Math.min(this.mBytesToWrite.length, i3 * 18)), new ChannelCallback() { // from class: com.inuker.bluetooth.library.channel.Channel.11
                @Override // com.inuker.bluetooth.library.channel.ChannelCallback
                public void onCallback(int i4) {
                    Channel.this.assertRuntime(false);
                    if (i4 != 0) {
                        BluetoothLog.m20504w(String.format(">>> packet %d write failed", Integer.valueOf(i2)));
                    }
                    boolean z2 = z;
                    if (z2) {
                        Channel.this.sendDataPacket(i2 + 1, z2);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrentState(ChannelState channelState) {
        assertRuntime(false);
        BluetoothLog.m20503v(String.format("%s: state = %s", getLogTag(), channelState));
        this.mCurrentState = channelState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPostState(ChannelEvent channelEvent, Object... objArr) {
        assertRuntime(false);
        BluetoothLog.m20503v(String.format("%s: state = %s, event = %s", getLogTag(), this.mCurrentState, channelEvent));
        for (ChannelStateBlock channelStateBlock : this.STATE_MACHINE) {
            if (channelStateBlock.state == this.mCurrentState && channelStateBlock.event == channelEvent) {
                channelStateBlock.handler.handleState(objArr);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void assertRuntime(boolean z) {
        if (Looper.myLooper() != (z ? Looper.getMainLooper() : this.mWorkerHandler.getLooper())) {
            throw new RuntimeException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (r2.equals("data") == false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void performOnRead(byte[] r7) {
        /*
            r6 = this;
            r0 = 0
            r6.assertRuntime(r0)
            com.inuker.bluetooth.library.channel.packet.Packet r7 = com.inuker.bluetooth.library.channel.packet.Packet.getPacket(r7)
            r1 = 2
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = r6.getLogTag()
            r2[r0] = r3
            r3 = 1
            r2[r3] = r7
            java.lang.String r4 = "%s: %s"
            java.lang.String r2 = java.lang.String.format(r4, r2)
            com.inuker.bluetooth.library.utils.BluetoothLog.m20504w(r2)
            java.lang.String r2 = r7.getName()
            r2.hashCode()
            int r4 = r2.hashCode()
            r5 = -1
            switch(r4) {
                case 96393: goto L42;
                case 98849: goto L37;
                case 3076010: goto L2e;
                default: goto L2c;
            }
        L2c:
            r1 = -1
            goto L4c
        L2e:
            java.lang.String r4 = "data"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L4c
            goto L2c
        L37:
            java.lang.String r1 = "ctr"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L40
            goto L2c
        L40:
            r1 = 1
            goto L4c
        L42:
            java.lang.String r1 = "ack"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L4b
            goto L2c
        L4b:
            r1 = 0
        L4c:
            switch(r1) {
                case 0: goto L64;
                case 1: goto L5a;
                case 2: goto L50;
                default: goto L4f;
            }
        L4f:
            goto L6d
        L50:
            com.inuker.bluetooth.library.channel.ChannelEvent r1 = com.inuker.bluetooth.library.channel.ChannelEvent.RECV_DATA
            java.lang.Object[] r2 = new java.lang.Object[r3]
            r2[r0] = r7
            r6.onPostState(r1, r2)
            goto L6d
        L5a:
            com.inuker.bluetooth.library.channel.ChannelEvent r1 = com.inuker.bluetooth.library.channel.ChannelEvent.RECV_CTR
            java.lang.Object[] r2 = new java.lang.Object[r3]
            r2[r0] = r7
            r6.onPostState(r1, r2)
            goto L6d
        L64:
            com.inuker.bluetooth.library.channel.ChannelEvent r1 = com.inuker.bluetooth.library.channel.ChannelEvent.RECV_ACK
            java.lang.Object[] r2 = new java.lang.Object[r3]
            r2[r0] = r7
            r6.onPostState(r1, r2)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inuker.bluetooth.library.channel.Channel.performOnRead(byte[]):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performSend(byte[] bArr, ChannelCallback channelCallback) {
        assertRuntime(false);
        if (this.mCurrentState != ChannelState.IDLE) {
            channelCallback.onCallback(-3);
            return;
        }
        this.mCurrentState = ChannelState.READY;
        this.mChannelCallback = (ChannelCallback) ProxyUtils.getUIProxy(channelCallback);
        int length = bArr.length;
        this.mTotalBytes = length;
        this.mFrameCount = getFrameCount(length);
        BluetoothLog.m20503v(String.format("%s: totalBytes = %d, frameCount = %d", getLogTag(), Integer.valueOf(this.mTotalBytes), Integer.valueOf(this.mFrameCount)));
        this.mBytesToWrite = Arrays.copyOf(bArr, bArr.length + 2);
        System.arraycopy(CRC16.get(bArr), 0, this.mBytesToWrite, bArr.length, 2);
        sendStartFlowPacket();
    }

    @Override // com.inuker.bluetooth.library.utils.proxy.ProxyInterceptor
    public boolean onIntercept(Object obj, Method method, Object[] objArr) {
        this.mWorkerHandler.obtainMessage(0, new ProxyBulk(obj, method, objArr)).sendToTarget();
        return true;
    }

    private String getLogTag() {
        return String.format("%s.%s", getClass().getSimpleName(), BluetoothContext.getCurrentMethodName());
    }

    private int getFrameCount(int i2) {
        return (((i2 + 2) - 1) / 18) + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startTimer() {
        startTimer(5000L);
    }

    private void startExceptionTimer() {
        startTimer(5000L, new Timer.TimerCallback(TIMER_EXCEPTION) { // from class: com.inuker.bluetooth.library.channel.Channel.14
            @Override // com.inuker.bluetooth.library.channel.Timer.TimerCallback
            public void onTimerCallback() throws TimeoutException {
                throw new TimeoutException();
            }
        });
    }

    private void startTimer(long j2) {
        startTimer(j2, this.mTimeoutHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startTimer(long j2, Timer.TimerCallback timerCallback) {
        BluetoothLog.m20503v(String.format("%s: duration = %d", getLogTag(), Long.valueOf(j2)));
        Timer.start(timerCallback, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopTimer() {
        BluetoothLog.m20503v(getLogTag());
        Timer.stop();
    }

    private boolean isTimerOn() {
        return Timer.isRunning();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isExceptionTimerOn() {
        return TIMER_EXCEPTION.equals(Timer.getName());
    }

    private boolean checkCRC(byte[] bArr, byte[] bArr2) {
        return ByteUtils.equals(bArr2, CRC16.get(bArr));
    }
}
