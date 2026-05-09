package priv.intellectual.property;


import org.hyperledger.fabric.contract.Context;
import org.hyperledger.fabric.contract.ContractInterface;
import org.hyperledger.fabric.contract.annotation.Contact;
import org.hyperledger.fabric.contract.annotation.Contract;
import org.hyperledger.fabric.contract.annotation.Default;
import org.hyperledger.fabric.contract.annotation.Info;
import org.hyperledger.fabric.contract.annotation.License;
import org.hyperledger.fabric.contract.annotation.Transaction;

@Contract(name = "common", info = @Info(title = "json Repository", description = "The hyperlegendary json repository", version = "0.0.1-SNAPSHOT", license = @License(name = "Apache 2.0 License", url = "http://www.apache.org/licenses/LICENSE-2.0.html"), contact = @Contact(email = "a.transfer@example.com", name = "Adrian Transfer", url = "https://hyperledger.example.com")))
@Default
public class Repository implements ContractInterface {

    @Transaction(intent = Transaction.TYPE.EVALUATE)
    public String Ping(final Context ctx) {
        return "Pong";

    }

    @Transaction(intent = Transaction.TYPE.SUBMIT)
    public String CreateBizRecord(final Context ctx, final String bizKey, final String jsonString) {
        String oldBizRecord = ctx.getStub().getStringState(bizKey);
        if (oldBizRecord != null && !oldBizRecord.isEmpty()) {
            System.out.println("Biz record already exists: " + bizKey + " " + oldBizRecord);
            throw new RuntimeException("Biz record already exists: " + bizKey);
        }
        ctx.getStub().putStringState(bizKey, jsonString);
        return ctx.getStub().getTxId();
    }

    @Transaction(intent = Transaction.TYPE.EVALUATE)
    public String GetBizRecord(final Context ctx, final String bizKey) {
        String bizRecord = ctx.getStub().getStringState(bizKey);
        if (bizRecord == null || bizRecord.isEmpty()) {
            System.out.println("Biz record not found: " + bizKey);
            throw new RuntimeException("Biz record not found: " + bizKey);
        }
        return bizRecord;
    }
}
