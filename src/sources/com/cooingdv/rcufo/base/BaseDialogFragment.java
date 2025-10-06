package com.cooingdv.rcufo.base;

import android.app.DialogFragment;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.cooingdv.rcufo.tools.IActions;
import com.cooingdv.rcufo.tools.IConstants;

/* loaded from: classes2.dex */
public class BaseDialogFragment extends DialogFragment implements IConstants, IActions {
    private Bundle bundle;
    private Toast mToast;
    public String TAG = getClass().getSimpleName();
    private boolean isShown = false;

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        if (this.isShown) {
            return;
        }
        if (fragmentManager == null) {
            Log.e(str, "BaseDialogFragment manager is null");
            return;
        }
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        beginTransaction.add(this, str);
        beginTransaction.commitAllowingStateLoss();
        this.isShown = true;
    }

    @Override // android.app.DialogFragment
    public void dismiss() {
        super.dismissAllowingStateLoss();
        this.isShown = false;
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.isShown = false;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.isShown = false;
    }

    public boolean isShowing() {
        return this.isShown;
    }

    public Bundle getBundle() {
        return this.bundle;
    }

    public void setBundle(Bundle bundle) {
        this.bundle = bundle;
    }

    public void showToast(String str, int i2) {
        if (getActivity() == null || TextUtils.isEmpty(str) || i2 < 0) {
            return;
        }
        Toast toast = this.mToast;
        if (toast == null) {
            this.mToast = Toast.makeText(getActivity().getApplicationContext(), str, i2);
        } else {
            toast.setText(str);
            this.mToast.setDuration(i2);
        }
        this.mToast.setGravity(17, 0, 0);
        this.mToast.show();
    }

    public void showShortToast(String str) {
        showToast(str, 0);
    }

    public void showShortToast(int i2) {
        showShortToast(getString(i2));
    }

    public void showLongToast(String str) {
        showToast(str, 1);
    }

    public void showLongToast(int i2) {
        showLongToast(getString(i2));
    }

    public void changeFragment(int i2, Fragment fragment, String str) {
        FragmentTransaction beginTransaction;
        if (fragment == null || getActivity() == null) {
            return;
        }
        try {
            FragmentManager childFragmentManager = getChildFragmentManager();
            if (childFragmentManager == null || (beginTransaction = childFragmentManager.beginTransaction()) == null) {
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                beginTransaction.replace(i2, fragment, str);
            } else {
                beginTransaction.replace(i2, fragment);
            }
            beginTransaction.addToBackStack(null);
            beginTransaction.commitAllowingStateLoss();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void changeFragment(int i2, Fragment fragment) {
        changeFragment(i2, fragment, null);
    }
}
