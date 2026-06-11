// 거래 내역을 관리하는 객체

import java.util.List;
import java.util.ArrayList;

public class TransactionManager {
  
  // 거래 내역
  private List<String> history = new ArrayList<>();

  public TransactionManager() {}

  // 거래 내역을 갱신합니다. (content: 새로 추가된 거래 내역)
  public void updateHistory(String content) {
    history.add(content);
  }

  // 거래 내역을 반환합니다
  public List<String> getHistory() {
    return history;
  }
}