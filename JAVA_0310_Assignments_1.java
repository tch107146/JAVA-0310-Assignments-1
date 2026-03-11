import java.util.Scanner;
import java.util.Random;

public class JAVA_0310_Assignments_1 {

    static class Player {
        private int id;             
        private String roleName;
        private String camp;        // Good, Bad, Neutral
        private boolean isAlive;

        public Player(int id, String roleName, String camp) {
            this.id = id;
            this.roleName = roleName;
            this.camp = camp;
            this.isAlive = true;
        }

        // 封裝：提供 public 的 Getters 與 Setters
        public int getId() { return id; }
        public String getRoleName() { return roleName; }
        public String getCamp() { return camp; }
        public boolean isAlive() { return isAlive; }
        public void setAlive(boolean alive) { this.isAlive = alive; }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("歡迎來到狼人殺擴充版 (Assignment 2)");
        
        System.out.print("請輸入【狼人】(Bad) 的數量: ");
        int werewolfCount = scanner.nextInt();
        System.out.print("請輸入【預言家】(Good) 的數量: ");
        int seerCount = scanner.nextInt();
        System.out.print("請輸入【平民】(Good) 的數量: ");
        int villagerCount = scanner.nextInt();
        System.out.print("請輸入【愚者】(Neutral) 的數量: ");
        int foolCount = scanner.nextInt();
        
        int totalPlayers = werewolfCount + seerCount + villagerCount + foolCount;
        
        Player[] players = new Player[totalPlayers];
        int currentIndex = 0;
        for (int i = 0; i < werewolfCount; i++) {
            players[currentIndex++] = new Player(0, "狼人", "Bad");
        }
        for (int i = 0; i < seerCount; i++) {
            players[currentIndex++] = new Player(0, "預言家", "Good");
        }
        for (int i = 0; i < villagerCount; i++) {
            players[currentIndex++] = new Player(0, "平民", "Good");
        }
        for (int i = 0; i < foolCount; i++) {
            players[currentIndex++] = new Player(0, "愚者", "Neutral");
        }
        
        Random rand = new Random();
        for (int i = 0; i < players.length; i++) {
            int swapIndex = rand.nextInt(players.length);
            Player temp = players[i];
            players[i] = players[swapIndex];
            players[swapIndex] = temp;
        }
        
        // ID (1 ~ N)
        for (int i = 0; i < players.length; i++) {
            players[i].id = i + 1; 
        }

        System.out.println("\n遊戲設定完成！總人數：" + totalPlayers);
        for (Player p : players) {
            System.out.println("玩家 " + p.getId() + " 是 " + p.getRoleName() + " (" + p.getCamp() + ")");
        }

        boolean gameOver = false;
        int dayCount = 1;

        while (!gameOver) {
            System.out.println("\n=== 第 " + dayCount + " 天 夜晚 ===");
            
            int killTarget = -1;
            for (Player p : players) { // for loop
                if (p.isAlive() && p.getRoleName().equals("狼人")) {
                    System.out.print("狼人 (玩家" + p.getId() + ") 請選擇要擊殺的玩家編號 (1-" + totalPlayers + "): ");
                    killTarget = scanner.nextInt();
                    break; 
                }
            }
            
            for (Player p : players) {
                if (p.isAlive() && p.getRoleName().equals("預言家")) {
                    System.out.print("預言家 (玩家" + p.getId() + ") 請選擇要查驗的玩家編號 (1-" + totalPlayers + "): ");
                    int checkTarget = scanner.nextInt();
                    if (checkTarget >= 1 && checkTarget <= totalPlayers) { // conditional statements (if)
                        Player target = players[checkTarget - 1];
                        System.out.println("[系統提示] 玩家 " + checkTarget + " 的陣營是：" + target.getCamp());
                    }
                    break;
                }
            }
            
            System.out.println("\n=== 第 " + dayCount + " 天 白天 ===");
            if (killTarget >= 1 && killTarget <= totalPlayers && players[killTarget - 1].isAlive()) {
                players[killTarget - 1].setAlive(false);
                System.out.println("昨晚，玩家 " + killTarget + " 遇害了！");
            } else {
                 System.out.println("昨晚是個平安夜！");
            }
            
            if (checkWinCondition(players)) break;

            System.out.println("\n開始白天投票環節...");
            int[] votes = new int[totalPlayers]; 
            for (Player p : players) {
                if (p.isAlive()) {
                    System.out.print("玩家 " + p.getId() + " 請投票給要放逐的玩家編號 (1-" + totalPlayers + "，輸入0棄權): ");
                    int voteFor = scanner.nextInt();
                    // nested if
                    if (voteFor >= 1 && voteFor <= totalPlayers) {
                        if (players[voteFor - 1].isAlive()) {
                            votes[voteFor - 1]++;
                        }
                    }
                }
            }
            
            int maxVotes = 0;
            int exTarget = -1;
            for (int i = 0; i < totalPlayers; i++) {
                if (votes[i] > maxVotes) {
                    maxVotes = votes[i];
                    exTarget = i + 1;
                }
            }
            
            if (exTarget != -1 && maxVotes > 0) {
                players[exTarget - 1].setAlive(false);
                System.out.println("玩家 " + exTarget + " 獲得最多票數 (" + maxVotes + "票)，被放逐了！");
                
                if (players[exTarget - 1].getRoleName().equals("愚者")) {
                    System.out.println("\n🤡 愚者被白天投票放逐了！愚者 (Neutral) 達成獨自獲勝條件！遊戲結束。");
                    break;
                }
            } else {
                System.out.println("沒有人被放逐。");
            }

            if (checkWinCondition(players)) break;
            
            dayCount++;
        }
        
        scanner.close();
        System.out.println("遊戲結束！");
    }

    private static boolean checkWinCondition(Player[] players) {
        int goodCount = 0;
        int badCount = 0;
        
        for (Player p : players) {
            if (p.isAlive()) {
                if (p.getCamp().equals("Good")) goodCount++;
                else if (p.getCamp().equals("Bad")) badCount++;
            }
        }
        
        if (badCount == 0) {
            System.out.println("\n🎉 所有狼人都被消滅了，好人陣營 (Good) 獲勝！");
            return true;
        } else if (badCount >= goodCount) {
            System.out.println("\n🐺 狼人數量已大於或等於好人數量，狼人陣營 (Bad) 獲勝！");
            return true;
        }
        return false;
    }
}