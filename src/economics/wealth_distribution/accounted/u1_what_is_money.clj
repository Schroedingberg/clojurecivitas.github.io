^{:kindly/hide-code true
  :clay             {:title  "What is money"
                     :quarto {:author   [:ameinel]
                              :type     :post
                              :date     "2026-12-26"
                              :category :clojure
                              :tags     [:clojure.math]}}}
(ns economics.wealth-distribution.accounted.u1-what-is-money)

;; Prior to money, spices, percious metals and gemstones were used as stores of wealth
;; that could be traded conveniently.

;; Money was first introduced as certificates for gold.
;; Subsequently that was dropped, and money is now an abstract claim.
;; Money is debt.

;; Let's take a quick detour into how personal debt works:

;; Alice's debt is Jamie's asset.

^:kind/table ^:kindly/hide-code
[["Who" "From" "To" "Amount"]
 ["Alice" "Loan" "Cash" 100]
 ["Jamie" "Cash" "Loan" 100]]

;; Accounting is a system of edge records
;; [Accounting for Computer Scientists](https://martin.kleppmann.com/2011/03/07/accounting-for-computer-scientists.html)
;; Assets, Expenses, and Liabilities sum to zero.

;; From an individuals perspective, your cash was credited and your loan was debited.

^:kind/table ^:kindly/hide-code
[["Who" "Account" "Type" "Amount"]
 ["Alice" "Cash" "Asset" 100]
 ["Alice" "Loan" "Liability" 100]
 ["Jamie" "Loan" "Assets" 100]
 ["Jamie" "Cash" "Liability" 100]]

;; Zero sum.

;; Loans include interest, which is not realized yet.
;; Implied future transactions will occur.

;; Let's return to money, here's how it started out

^:kind/table ^:kindly/hide-code
[["Who" "Account" "Type" "Amount"]
 ["Alice" "Cash" "Asset" 100]
 ["Alice" "Gold" "Liability" 100]
 ["Government" "Gold" "Assets" 100]
 ["Government" "Cash" "Liability" 100]]

;; But the goverenment no longer backs money with gold,
;; instead it can simply print more cash.
;; That sounds great, except that printing cash lowers the value of existing cash.
;; So when governements want to spend, instead of printing cash they borrow cash.
;; These are called treasury bonds.

^:kind/table ^:kindly/hide-code
[["Who" "Account" "Type" "Amount"]
 ["Government" "Cash" "Asset" 100]
 ["Government" "Loan" "Liability" 100]
 ["Jamie" "Loan" "Assets" 100]
 ["Jamie" "Cash" "Liability" 100]]

;; Just like loans, bonds include interest, which is not realized yet.
;; Implied future transactions will occur.

;; Bonds are considered low risk because the goverment is assumed to be more credible than an individual.
;; But unlike an individual loan, the government always has the option to print currency.

;; Is government debt good or bad?

;; Good: smart investments pay off. can stimulate growth.
;; Bad: wealth distribution effect. leverage is dangerous.

;; Germany vs US
;; Good or bad relative to what exactly??
;; Not helpful analytical categories.

;; How can we discuss this quantitatively?






;; We are Alice, and we want to buy a computer.

;; Initial state

;;(def state {})

;; Transactions

(def txs1
  [{:from ["Liabilities" "US Government" "Finance Department"]
    :to ["Assets" "Cash"]
    :amount 10}
   {:from ["Liabilities" "Computer Store"]
    :to ["Assets" "Equipment" "Office Computer"]
    :amount 500}])

(defn txs->balances [balances txs]
  (reduce (fn [acc {:keys [from to amount]}]
            (-> acc
                (update from (fnil - 0) amount)
                (update to (fnil + 0) amount)))
          balances
          txs))

(def balances1
  (txs->balances {} txs1))

;; Simplest version
(= balances1
   {["Assets" "Cash"] 10
    ["Assets" "Equipment" "Office Computer"] 500
    ["Liabilities" "US Government" "Finance Department"]  -10
    ["Liabilities" "Computer Store"] -500})

;; Accounting equation:
;; $$
;; Assets = Liabilities + Equity
;; $$

;; Keeping a bit more context

(defn balanced? [state]
  (zero? (reduce + (vals state))))

(balanced? balances1)

(defn history [state txs]
  (reduce (fn [acc {:keys [from to amount] :as tx}]
            (-> acc
                (update-in [from :balance] (fnil - 0) amount)
                (update-in [to :balance] (fnil + 0) amount)
                (update-in [from :history] conj (dissoc tx :from))
                (update-in [to :history] conj (dissoc tx :to))))
          state
          txs))

(history {} txs1)

;; Q: Why am I not ballanced?
;; A: Always an error of entry/record.
;; Rigor: Enforced to always be ballanced.

;; Cost of goods sold to determine profit.
;; Average cost accounting, or FIFO accounting.
;; When costs are queued, you need the queue to act on.
;; Transpose them to batches etc...

(def txs2
  [{:from ["Liabilities" "US Government" "Finance Department"]
    :to ["Assets" "Cash"]
    :amount 10}
   {:from ["Liabilities" "Computer Store"]
    :to ["Assets" "Equipment" "Office Computer"]
    :amount 500}])

(txs->balances balances1 txs2)
