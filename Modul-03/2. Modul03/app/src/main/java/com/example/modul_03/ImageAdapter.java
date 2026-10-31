package com.example.modul_03;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;

public class ImageAdapter extends BaseAdapter {
    private Context mContext;

    // 1. Constructor untuk menerima Context dari MainActivity
    public ImageAdapter(Context c) {
        mContext = c;
    }

    // 2. Mengembalikan jumlah total gambar yang ada di array
    @Override
    public int getCount() {
        return mThumbIds.length;
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    // 3. Membuat atau mengatur ulang ImageView untuk setiap item di GridView
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ImageView imageView;

        if (convertView == null) {
            // Jika belum ada view yang bisa dipakai ulang, buat ImageView baru
            imageView = new ImageView(mContext);
            // Mengatur ukuran gambar (lebar 300px, tinggi 300px) dan jenis skala gambar
            imageView.setLayoutParams(new GridView.LayoutParams(300, 300));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setPadding(8, 8, 8, 8);
        } else {
            imageView = (ImageView) convertView;
        }

        // Memasang gambar berdasarkan posisi index dari array mThumbIds
        imageView.setImageResource(mThumbIds[position]);
        return imageView;
    }

    // 4. Array untuk menampung ID gambar dari folder res/drawable
    // PENTING: Ganti nama-nama di bawah dengan file gambar asli yang ada di folder drawable Anda!
    public Integer[] mThumbIds = {
            R.drawable.pic_1, R.drawable.pic_2,
            R.drawable.pic_3, R.drawable.pic_4,
            R.drawable.pic_5, R.drawable.pic_6,
            R.drawable.pic_7, R.drawable.pic_8,
            R.drawable.pic_9, R.drawable.pic_10,
            R.drawable.pic_11, R.drawable.pic_12,
            R.drawable.pic_13, R.drawable.pic_14,
            R.drawable.pic_15
    };
}