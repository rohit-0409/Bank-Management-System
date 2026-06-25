import com.mysql.cj.xdevapi.UpdateResult;

import javax.swing.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Account {

    private String cardNumber,pinNumber;

    String bankQuery = "select * from bank where cardNo = ? and pin = ?";
    String updateAccountQuery =
            "UPDATE bank SET balance = ?, transactionInfo = ? WHERE cardNo = ?";

    Account(String cardNo,String pinNo){
        this.cardNumber = cardNo;
        this.pinNumber = pinNo;
    }

    private ResultSet getAccountInfo(){
        try {
            Conn conn = new Conn();
            PreparedStatement ps = conn.c.prepareStatement(bankQuery);
            ps.setString(1,cardNumber);
            ps.setString(2,pinNumber);

            ResultSet rs = ps.executeQuery();
            return rs;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    private void updateBalance(Double balance,String transactionType){
        try {
            Conn con = new Conn();
            PreparedStatement ps = con.c.prepareStatement(updateAccountQuery);
            ps.setString(1,String.valueOf(balance));
            ps.setString(2,transactionType);
            ps.setString(3,cardNumber);

            ps.executeUpdate();

        }catch (Exception e){
            System.out.println(e.getMessage());
            return;
        }

        String msg = "Balance: "+balance;
        JOptionPane.showMessageDialog(null,msg);
    }

    public double getBalance(){
        ResultSet rs = getAccountInfo();
        try {
            if (rs.next()){
                return Double.parseDouble(rs.getString("balance"));
            }else{
                JOptionPane.showMessageDialog(null,"Failed to get account info");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
            JOptionPane.showMessageDialog(null,"Failed to get account info");
        }
        return -1;
    }

    public double deposit(double amount){
        double balance = getBalance();
        if (balance<0){
            JOptionPane.showMessageDialog(null,"Something went wrong. Try again!");
            return -1;
        }

        System.out.println(balance);
        balance+=amount;
        System.out.println(balance);

        updateBalance(balance,"deposit");
        return 1;
    }

    public double withdraw(double amount){
        System.out.println("init withdrawl");
        double balance = getBalance();
        if (balance<amount)
            return -1;

        balance-=amount;
        updateBalance(balance,"withdrawn");
        return 1;
    }
}
