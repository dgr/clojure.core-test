(ns clojure.set-test.union
  (:require [clojure.set :as set]
            [clojure.test :as t :refer [are deftest is testing]]
            [clojure.core-test.portability :as p #?(:cljs :refer-macros :default :refer) [when-var-exists]]))

(when-var-exists set/union

  ;; DOCSTRING:
  ;; clojure.set/union
  ;; []
  ;; [s1]
  ;; [s1 s2]
  ;; [s1 s2 & sets]
  ;; Return a set that is the union of the input sets

  (deftest test-union
    (testing "zero arguments"
      (is (= #{} (set/union))))

    (testing "one set"
      (is (= #{} (set/union #{})))
      (is (= #{:a :b} (set/union #{:a :b}))))

    (testing "two sets"
      (is (= #{:a :b :c}
             (set/union #{:a :b} #{:b :c})))
      (is (= #{nil false :a :b}
             (set/union #{nil false :a} #{false nil :b}))))

    (testing "hash-set and sorted-set inputs"
      (are [expected s1 s2]
          (= expected (set/union s1 s2))
        #{1 2 3} (hash-set 1 2) (hash-set 2 3)
        #{1 2 3} (sorted-set 1 2) (sorted-set 2 3)
        #{1 2 3} (hash-set 1 2) (sorted-set 2 3)
        #{1 2 3} (sorted-set 1 2) (hash-set 2 3)))

    (testing "three or more sets"
      (is (= #{:a :b :c :d}
             (set/union #{:a :b} #{} #{:b :c} #{:a :d})))
      (is (= #{1 2 3 4}
             (set/union (sorted-set 1 2) (hash-set 2 3) (sorted-set 4))))
      (is (= #{1 2 3 4}
             (set/union (hash-set 1 2) (sorted-set 2 3) (hash-set 4)))))))
