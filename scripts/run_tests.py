#!/usr/bin/env python3
import argparse, csv, json, os, time, urllib.request, urllib.error
from pathlib import Path

def post(url, question):
    data=json.dumps({"question":question}, ensure_ascii=False).encode()
    req=urllib.request.Request(url, data=data, headers={"Content-Type":"application/json"}, method="POST")
    with urllib.request.urlopen(req, timeout=60) as r:
        return json.loads(r.read().decode())

def main():
    p=argparse.ArgumentParser()
    p.add_argument("--url", default="http://localhost:8080/ask")
    p.add_argument("--runs", type=int, default=3)
    p.add_argument("--temperature", type=float, default=0.0)
    p.add_argument("--dataset", default="testdata/lab2-testset.csv")
    a=p.parse_args()
    rows=list(csv.DictReader(open(a.dataset,encoding="utf-8-sig")))
    Path("logs").mkdir(exist_ok=True)
    summary=[]
    for run in range(1,a.runs+1):
        out=[]
        for row in rows:
            try:
                result=post(a.url,row["question"])
                calls=result.get("toolCalls",[])
                actual=calls[0] if calls else "none"
                answer=result.get("answer","")
                tool_ok=actual==row["expected_tool"]
                answer_ok=row["expected_answer"].casefold() in answer.casefold()
                out.append({**row,"actual_tool":actual,"answer":answer,"tool_correct":tool_ok,"answer_correct":answer_ok,"error":""})
            except Exception as e:
                out.append({**row,"actual_tool":"error","answer":"","tool_correct":False,"answer_correct":False,"error":str(e)})
            time.sleep(0.2)
        path=Path(f"logs/run-{run}.csv")
        with path.open("w",newline="",encoding="utf-8-sig") as f:
            w=csv.DictWriter(f,fieldnames=list(out[0].keys())); w.writeheader(); w.writerows(out)
        tool_rows=[x for x in out if x["expected_tool"]!="none"]
        no_tool=[x for x in out if x["expected_tool"]=="none"]
        tool_acc=sum(x["tool_correct"] for x in tool_rows)/len(tool_rows) if tool_rows else 0
        answer_acc=sum(x["answer_correct"] for x in out)/len(out) if out else 0
        no_tool_acc=sum(x["actual_tool"]=="none" for x in no_tool)/len(no_tool) if no_tool else 0
        summary.append((run,tool_acc,answer_acc,no_tool_acc))
        print(f"Run {run}: tool_accuracy={tool_acc:.1%}; answer_accuracy={answer_acc:.1%}; correct_no_tool={no_tool_acc:.1%}")
    print("Summary:",summary)
if __name__=="__main__": main()
