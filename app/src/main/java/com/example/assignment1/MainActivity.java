
package com.example.assignment1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.example.assignment1.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity implements Fragment2.OnDataPass {

    private ActivityMainBinding binding;
    private int currentFragment = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // تفعيل الـ Binding بشكل صحيح
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // عرض الشاشة الأولى عند البداية
        showFragment1();

        // داخل MainActivity.java في onCreate
        binding.buttonContinue.setOnClickListener(view -> {
            if (currentFragment == 1) {
                navigateToFragment2();
            } else if (currentFragment == 2) {
                // الوصول للـ Fragment الحالي المعروض في الحاوية
                Fragment2 f2 = (Fragment2) getSupportFragmentManager().findFragmentById(binding.fragmentContainer.getId());

                if (f2 != null) {
                    String name = f2.getUserName();
                    if (!TextUtils.isEmpty(name)) {
                        // إذا وجد الاسم، نقوم بالانتقال
                        onDataSubmitted(name);
                    } else {
                        // إذا كان الاسم فارغاً
                        Toast.makeText(this, "من فضلك أدخل الاسم أولاً", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(this, "خطأ: لا يمكن العثور على الشاشة الثانية", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
    // أضف هذه الدالة داخل MainActivity.java
    public void updateUIFromFragment3(boolean isChecked) {
        if (binding != null) {
            // تعطيل أو تفعيل الزر بناءً على حالة الـ CheckBox
            binding.buttonContinue.setEnabled(isChecked);

            // تغيير نص الزر عند التفعيل ليصبح "Finish" كما هو مطلوب غالباً في الواجبات
            if (isChecked) {
                binding.buttonContinue.setText("Finish");
            } else {
                binding.buttonContinue.setText("Continue");
            }
        }
    }
    private void showFragment1() {
        getSupportFragmentManager().beginTransaction()
                .replace(binding.fragmentContainer.getId(), new Fragment1())
                .commit();
    }

    private void navigateToFragment2() {
        getSupportFragmentManager().beginTransaction()
                .replace(binding.fragmentContainer.getId(), new Fragment2())
                .addToBackStack(null)
                .commit();
        currentFragment = 2;
    }


    @Override
    public void onDataSubmitted(String name) {
        // هذا الكود هو المسؤول عن الانتقال الفعلي
        getSupportFragmentManager().beginTransaction()
                .replace(binding.fragmentContainer.getId(), Fragment3.newInstance(name))
                .addToBackStack(null)
                .commit();

        currentFragment = 3;
        binding.buttonContinue.setEnabled(false); // تعطيل الزر حتى يوافق على الشروط في الشاشة 3
    }
}