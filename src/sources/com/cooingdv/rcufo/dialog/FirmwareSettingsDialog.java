package com.cooingdv.rcufo.dialog;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.cooingdv.rcufo.C3197R;
import com.cooingdv.rcufo.base.BaseDialogFragment;
import com.cooingdv.rcufo.tools.IConstants;
import com.cooingdv.rcufo.tools.PreferencesHelper;

/* loaded from: classes2.dex */
public class FirmwareSettingsDialog extends BaseDialogFragment implements View.OnClickListener {
    private String[] cameraItems;
    private boolean isDoubleCamera;
    private String[] resolutionItems;
    private TextView tvCamera;
    private TextView tvChannel;
    private TextView tvName;
    private TextView tvResolution;
    private String[] wifiNameItems;
    private int name = 0;
    private int resolution = 0;
    private int channel = 0;
    private int camera = 0;
    private int number = 26;

    @Override // com.cooingdv.rcufo.base.BaseDialogFragment, android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.cooingdv.rcufo.base.BaseDialogFragment, android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C3197R.layout.dialog_firmware_settings, viewGroup, false);
        if (getDialog() != null) {
            getDialog().requestWindowFeature(1);
        }
        this.tvName = (TextView) inflate.findViewById(C3197R.id.dialog_firmware_setting_ssid_tv);
        this.tvResolution = (TextView) inflate.findViewById(C3197R.id.dialog_firmware_setting_resolution_tv);
        this.tvChannel = (TextView) inflate.findViewById(C3197R.id.dialog_firmware_setting_channel_tv);
        this.tvCamera = (TextView) inflate.findViewById(C3197R.id.dialog_firmware_setting_camera_tv);
        TextView textView = (TextView) inflate.findViewById(C3197R.id.dialog_firmware_setting_cancel);
        TextView textView2 = (TextView) inflate.findViewById(C3197R.id.dialog_firmware_setting_ok);
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
        return inflate;
    }

    @Override // com.cooingdv.rcufo.base.BaseDialogFragment, android.app.DialogFragment, android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() == null || getDialog() == null || getDialog().getWindow() == null) {
            return;
        }
        WindowManager.LayoutParams attributes = getDialog().getWindow().getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        attributes.gravity = 17;
        getDialog().getWindow().setAttributes(attributes);
        getDialog().getWindow().setBackgroundDrawableResource(C3197R.drawable.bg_dialog);
        SharedPreferences sharedPreferences = PreferencesHelper.getSharedPreferences(getActivity().getApplicationContext());
        this.name = sharedPreferences.getInt(IConstants.FIRMWARE_SETTING_NAME_KEY, 0);
        this.resolution = sharedPreferences.getInt(IConstants.FIRMWARE_SETTING_RESOLUTION_KEY, 0);
        this.channel = sharedPreferences.getInt(IConstants.FIRMWARE_SETTING_CHANNEL_KEY, 0);
        this.camera = sharedPreferences.getInt(IConstants.FIRMWARE_SETTING_CAMERA_KEY, 0);
        boolean z = sharedPreferences.getBoolean(IConstants.FIRMWARE_SETTING_DOUBLE_CAMERA_KEY, false);
        this.isDoubleCamera = z;
        if (z) {
            this.wifiNameItems = getResources().getStringArray(C3197R.array.firmware_wifi_name_list2);
            int i2 = this.resolution;
            if (i2 == 2) {
                this.number = 43;
            } else if (i2 == 3) {
                this.number = 44;
            } else {
                this.number = 41;
            }
        } else {
            this.wifiNameItems = getResources().getStringArray(C3197R.array.firmware_wifi_name_list1);
            int i3 = this.resolution;
            if (i3 == 1) {
                this.number = 27;
            } else if (i3 == 2) {
                this.number = 29;
            } else if (i3 == 3) {
                this.number = 30;
            } else {
                this.number = 26;
            }
        }
        this.resolutionItems = getResources().getStringArray(C3197R.array.firmware_resolution_list);
        this.cameraItems = getResources().getStringArray(C3197R.array.firmware_camera_list);
        this.tvName.setText(this.wifiNameItems[this.name]);
        this.tvResolution.setText(this.resolutionItems[this.resolution]);
        this.tvChannel.setText(String.valueOf(this.channel + 1));
        this.tvCamera.setText(this.cameraItems[this.camera]);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.cooingdv.rcufo.base.BaseDialogFragment, android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (getActivity() == null || getDialog() == null || view == null) {
            return;
        }
        int id = view.getId();
        if (id == C3197R.id.dialog_firmware_setting_cancel) {
            dismiss();
        } else {
            if (id != C3197R.id.dialog_firmware_setting_ok) {
                return;
            }
            dismiss();
        }
    }
}
