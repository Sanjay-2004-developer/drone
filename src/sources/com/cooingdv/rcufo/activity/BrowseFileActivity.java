package com.cooingdv.rcufo.activity;

import android.content.Intent;
import android.os.Bundle;
import com.cooingdv.rcufo.C3197R;
import com.cooingdv.rcufo.base.BaseActivity;
import com.cooingdv.rcufo.base.BaseFragment;
import com.cooingdv.rcufo.fragment.BrowseSelectFragment;
import com.cooingdv.rcufo.tools.IConstants;

/* loaded from: classes2.dex */
public class BrowseFileActivity extends BaseActivity {
    @Override // com.cooingdv.rcufo.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C3197R.layout.activity_browse_file);
        getWindow().addFlags(128);
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra(IConstants.KEY_DIR_TYPE) : IConstants.VIEW_FRONT;
        BaseFragment baseFragment = (BaseFragment) getSupportFragmentManager().findFragmentByTag(IConstants.FRAGMENT_TAG_BROWSE_SELECT);
        if (baseFragment == null) {
            baseFragment = new BrowseSelectFragment();
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString(IConstants.KEY_DIR_TYPE, stringExtra);
        baseFragment.setBundle(bundle2);
        changeFragment(C3197R.id.browse_file_frame_layout, baseFragment, IConstants.FRAGMENT_TAG_BROWSE_SELECT, true);
    }

    @Override // com.cooingdv.rcufo.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        setLanguage();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // com.cooingdv.rcufo.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (Thread.currentThread().isAlive()) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (((BaseFragment) getSupportFragmentManager().findFragmentById(C3197R.id.browse_file_frame_layout)) instanceof BrowseSelectFragment) {
            finish();
        } else {
            super.onBackPressed();
        }
    }
}
