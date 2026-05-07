package com.example.cdauthy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AccountAdapter extends RecyclerView.Adapter<AccountAdapter.AccountViewHolder> {
    private List<Account> accounts = new ArrayList<>();

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
        notifyDataSetChanged();
    }

    public void updateCodes() {
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AccountViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_account, parent, false);
        return new AccountViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AccountViewHolder holder, int position) {
        Account account = accounts.get(position);
        holder.textIssuer.setText(account.issuer);
        holder.textAccount.setText(account.account);
        holder.textCode.setText(VerificationEngine.generateCode(account.secret));
        holder.progressTimer.setProgress(VerificationEngine.getRemainingSeconds());
    }

    @Override
    public int getItemCount() {
        return accounts.size();
    }

    static class AccountViewHolder extends RecyclerView.ViewHolder {
        TextView textIssuer, textAccount, textCode;
        ProgressBar progressTimer;

        public AccountViewHolder(@NonNull View itemView) {
            super(itemView);
            textIssuer = itemView.findViewById(R.id.text_issuer);
            textAccount = itemView.findViewById(R.id.text_account);
            textCode = itemView.findViewById(R.id.text_code);
            progressTimer = itemView.findViewById(R.id.progress_timer);
        }
    }
}
