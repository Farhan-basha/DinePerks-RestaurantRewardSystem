package com.dineperks.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@Document(collection = "rewards")
public class Reward {
//    @Id
//    private String id;
//    private String title;
//    private String description;
//    private int requiredPoints;
//    private boolean active = true;
        @Id
        private String id;

        private String name;

        private int requiredPoints;   // ✅ ADD THIS LINE

        private boolean redeemed;

        // getters & setters
        public int getRequiredPoints() {
            return requiredPoints;
        }

        public void setRequiredPoints(int requiredPoints) {
            this.requiredPoints = requiredPoints;
        }

        public boolean isRedeemed() {
            return redeemed;
        }

        public void setRedeemed(boolean redeemed) {
            this.redeemed = redeemed;
        }
}
