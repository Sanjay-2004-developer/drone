package com.inuker.bluetooth.library.connect.request;

import com.inuker.bluetooth.library.Constants;
import com.inuker.bluetooth.library.connect.listener.RequestMtuListener;
import com.inuker.bluetooth.library.connect.response.BleGeneralResponse;

/* loaded from: classes3.dex */
public class BleMtuRequest extends BleRequest implements RequestMtuListener {
    private int mMtu;

    public BleMtuRequest(int i2, BleGeneralResponse bleGeneralResponse) {
        super(bleGeneralResponse);
        this.mMtu = i2;
    }

    @Override // com.inuker.bluetooth.library.connect.request.BleRequest
    public void processRequest() {
        int currentStatus = getCurrentStatus();
        if (currentStatus == 0) {
            onRequestCompleted(-1);
            return;
        }
        if (currentStatus == 2) {
            requestMtu();
        } else if (currentStatus == 19) {
            requestMtu();
        } else {
            onRequestCompleted(-1);
        }
    }

    private void requestMtu() {
        if (!requestMtu(this.mMtu)) {
            onRequestCompleted(-1);
        } else {
            startRequestTiming();
        }
    }

    @Override // com.inuker.bluetooth.library.connect.listener.RequestMtuListener
    public void onMtuChanged(int i2, int i3) {
        stopRequestTiming();
        if (i3 == 0) {
            putIntExtra(Constants.EXTRA_MTU, i2);
            onRequestCompleted(0);
        } else {
            onRequestCompleted(-1);
        }
    }
}
