package com.example.cepsepet;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class BilgiFragment extends Fragment {

    private static final String ARG_SAYFA = "sayfa";
    public static final String HESABIM = "hesabim";
    public static final String ILETISIM = "iletisim";
    public static final String KVKK = "kvkk";

    public BilgiFragment() {
        super();
    }

    // Hangi bilgi sayfasının açılacağını belirle
    public static BilgiFragment yeni(String sayfa) {

        BilgiFragment fragment = new BilgiFragment();

        Bundle args = new Bundle();
        args.putString(ARG_SAYFA, sayfa);

        fragment.setArguments(args);

        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.fragment_bilgi,
                container,
                false);
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        TextView txtBaslik =
                view.findViewById(R.id.txtBilgiBaslik);

        TextView txtIcerik =
                view.findViewById(R.id.txtBilgiIcerik);

        String sayfa = HESABIM;

        if (getArguments() != null) {
            sayfa = getArguments().getString(
                    ARG_SAYFA, HESABIM);
        }

        switch (sayfa) {

            case HESABIM:

                txtBaslik.setText(R.string.hesabim);

                String adSoyad =
                        KullaniciDeposu.getAdSoyad(requireContext());

                String kullaniciAdi =
                        KullaniciDeposu.getKullaniciAdi(requireContext());

                String eposta =
                        KullaniciDeposu.getEposta(requireContext());

                txtIcerik.setText(
                        getString(
                                R.string.hesap_bilgileri,
                                adSoyad,
                                kullaniciAdi,
                                eposta));
                break;

            case ILETISIM:

                txtBaslik.setText(R.string.iletisim);
                txtIcerik.setText(R.string.iletisim_bilgi);
                break;

            case KVKK:

                txtBaslik.setText(R.string.kvkk);
                txtIcerik.setText(R.string.kvkk_bilgi);
                break;

            default:
                txtBaslik.setText(R.string.ana_sayfa);
                txtIcerik.setText("");
                break;
        }
    }
}