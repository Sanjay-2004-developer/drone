package com.inuker.bluetooth.library.receiver.listener;

/* loaded from: classes3.dex */
public abstract class BluetoothBondStateChangeListener extends BluetoothReceiverListener {
    @Override // com.inuker.bluetooth.library.receiver.listener.BluetoothReceiverListener
    public String getName() {
        return "BluetoothBondStateChangeListener";
    }

    protected abstract void onBondStateChanged(String str, int i2);

    @Override // com.inuker.bluetooth.library.receiver.listener.AbsBluetoothListener
    public void onInvoke(Object... objArr) {
        onBondStateChanged((String) objArr[0], ((Integer) objArr[1]).intValue());
    }
}
