    from scipy.stats import chisquare

    observed = [30,20,25]
    expected = [25,25,25]

    chi2, p = chisquare(observed, expected)

    print("Observed value", observed)
    print("Expected value", expected)
    print("chisqaure value", round(chi2,2))
    print("p value", round(p,4))

    if p < 0.05:
        print("Reject Null Hypothesis (Significant Differance!)")
    else:
        print("Accept Null Hypothesis (No Significant Differance!)")
