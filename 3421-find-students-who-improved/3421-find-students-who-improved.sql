with cts as(
    select *,
    ROW_NUMBER() over (
        partition by student_id,subject
        order by exam_date
    ) as rn1,
    ROW_NUMBER() over (
        partition by student_id,subject
        order by exam_date desc
    ) as rn2
    from Scores
)
select a.student_id as student_id,
    a.subject as subject,
    a.score as first_score,
    b.score as latest_score
    from cts a
    join cts b
    on a.student_id=b.student_id
    and a.subject =b.subject 
    where a.rn1=1 and b.rn2=1
        and b.score>a.score