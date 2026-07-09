package repository;

import contains.AppContains;
import entity.User;
import util.Helper;

import java.util.List;

public class BankRepository {
    public void saveSystemLog(String log){
        Helper.writeFile(AppContains.SYS_PATH_LOG, log, true);
    }

    public void saveTranferHistory(String tranferDetail){
        Helper.writeFile(AppContains.SYS_PATH_TRANFER, tranferDetail, true);
    }

    public List<String> viewTranferHistory(){
        return Helper.readFileToList(AppContains.SYS_PATH_TRANFER);
    }
}
